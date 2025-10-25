package com.neuralforge.ai.llm_service.infrastructure.client.gemin.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class GeminiCandidate implements Serializable {
    @Serial
    private static final long serialVersionUID = 168030303058732298L;

    private GeminiContent content;
}
