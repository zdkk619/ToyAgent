package com.zdkk.ai.llm;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * @author zdkk
 * @description
 * @create 2026-12-30 20:30
 */
public final class Models {
    private static String baseUrl;
    private static String apiKey;
    private static String modelName;

    static {
        load();
    }
    private static void load() {
        Properties properties = new Properties();
        Path path = Path.of("config.properties");
        if (Files.exists(path)) {
            try (var in = Files.newInputStream(path)) {
                properties.load(in);
                baseUrl = properties.getProperty("base-url");
                apiKey = properties.getProperty("api-key");
                modelName = properties.getProperty("model");
            } catch (Exception e) {
                System.err.println("[ToyAgent] 读取 config.properties 失败: " + e.getMessage());
            }
        }
    }

    public static OpenAiChatModel openAiChatModel() {
        return new OpenAiChatModel(modelName, baseUrl, apiKey);
    }
}
