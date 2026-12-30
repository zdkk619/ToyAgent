package com.zdkk.ai.agent;

import java.util.List;
import java.util.Map;

/**
 * @author zdkk
 * @description
 * @create 2026-12-30 20:36
 */
public interface Agent {
    String name();

    String chat(String input);

    default List<Map<String, Object>> trace() {
        return List.of();
    }

    default void reset() {
        // do nothing
    }
}
