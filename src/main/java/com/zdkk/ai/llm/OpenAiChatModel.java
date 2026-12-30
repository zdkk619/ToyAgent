package com.zdkk.ai.llm;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zdkk
 * @description
 * @create 2026-12-30 20:02
 */
public final class OpenAiChatModel implements ChatModel {
    private final String model;
    private final String baseUrl;
    private final String apiKey;
    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

    public OpenAiChatModel(String model, String baseUrl, String apiKey) {
        this.model = model.replaceAll("/+$", "");
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
    }

    @Override
    public String chat(List<Message> messages) {
        // 组装请求体
        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("messages", messages.stream().map(message -> Map.of("role", message.role(), "content", message.content())).toList());
        body.put("temperature", 0.8);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .timeout(Duration.ofSeconds(300))
                .POST(HttpRequest.BodyPublishers.ofString(Json.write(body)))
                .build();
        try {
            HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (httpResponse.statusCode() != 200) {
                throw  new IllegalStateException("LLM调用失败 HTTP " + httpResponse.statusCode() + ": " + snippet(httpResponse.body()));
            }
            Object parse = Json.parse(httpResponse.body());
            Object message = ((Map<?, ?>) ((List<?>) ((Map<?, ?>) parse).get("choices")).get(0)).get("message");
            return (String) ((Map<?, ?>) message).get("content");
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private String snippet(String body) {
        if (body == null) {
            return "";
        }
        return body.length() > 300 ? body.substring(0, 300) + "..." : body;
    }
}
