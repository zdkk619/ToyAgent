package com.zdkk.ai.agent.chapter02;

import com.zdkk.ai.agent.Agent;
import com.zdkk.ai.llm.ChatModel;
import com.zdkk.ai.llm.Message;
import com.zdkk.ai.llm.Models;

import java.util.List;

/**
 * @author zdkk
 * @description
 * @create 2026-12-30 21:05
 */
public interface PromptAgent extends Agent {
    class Impl implements PromptAgent {
        private final ChatModel chatModel;
        private final String SYSTEM_PROMPT = """
                # 角色
                你是zdkk的学习助手，专注于讲清楚Agent的原理与工程实践。
                
                # 背景
                读者是正在学习Agent的后端开发工程师，熟悉后端技术，但是对AI领域的内容比较陌生。
                
                # 任务与约束
                1. 回答使用简体中文，口语化但专业。
                2. 先说结论，再展开解释，涉及概念时进行生活化类别。
                3. 若用户要求“用一句话”回答，输出必须用一句话回答。
                4. 不确定的问题，输出“我还不确定，需要更多背景信息”，禁止瞎编乱造。
                """;
        public Impl(ChatModel chatModel) {
            this.chatModel = chatModel;
        }

        @Override
        public String name() {
            return "Prompt Agent";
        }

        @Override
        public String chat(String input) {
            return chatModel.chat(List.of(
                    Message.system(SYSTEM_PROMPT),
                    Message.user(input)));
        }
    }

    public static void main(String[] args) {
        Impl agent = new Impl(Models.openAiChatModel());
        System.out.println(agent.chat("什么是提示词工程？"));
    }
}
