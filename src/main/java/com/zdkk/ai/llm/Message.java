package com.zdkk.ai.llm;

/**
 * @author zdkk
 * @description
 * @create 2026-12-30 20:00
 */
public record Message(String role, String content) {
    public static Message system(String content) {
        return new Message("system", content);
    }
    public static Message user(String content) {
        return new Message("user", content);
    }
    public static Message assistant(String content) {
        return new Message("assistant", content);
    }
}
