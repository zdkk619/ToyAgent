package com.zdkk.ai.agent.chapter01;

import com.zdkk.ai.agent.Agent;
import com.zdkk.ai.llm.ChatModel;
import com.zdkk.ai.llm.Message;
import com.zdkk.ai.llm.Models;

import java.util.List;

/**
 * @author zdkk
 * @description
 * @create 2026-12-30 20:38
 */
public interface ChatAgent extends Agent {
    class Impl implements ChatAgent {
        private final ChatModel chatModel;
        public Impl(ChatModel chatModel) {
            this.chatModel = chatModel;
        }
        @Override
        public String name() {
            return "Chat Agent";
        }

        @Override
        public String chat(String input) {
            return chatModel.chat(List.of(Message.user(input)));
        }
    }

    static void main(String[] args) {
        Impl agent = new Impl(Models.openAiChatModel());
        String content = agent.chat("你好，请介绍下你自己");
        System.out.println(content);
    }
}
