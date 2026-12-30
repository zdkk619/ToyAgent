package com.zdkk.ai.llm;

import java.util.List;

/**
 * @author zdkk
 * @description
 * @create 2026-12-30 20:00
 */
public interface ChatModel {
    String chat(List<Message> messages);
}
