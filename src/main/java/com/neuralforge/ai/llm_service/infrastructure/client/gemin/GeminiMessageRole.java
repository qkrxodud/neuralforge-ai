package com.neuralforge.ai.llm_service.infrastructure.client.gemin;

import com.fasterxml.jackson.annotation.JsonValue;

public enum GeminiMessageRole {
    USER,
    MODEL;

    @JsonValue
    @Override
    public String toString() {
        return name().toLowerCase();
    }
}
