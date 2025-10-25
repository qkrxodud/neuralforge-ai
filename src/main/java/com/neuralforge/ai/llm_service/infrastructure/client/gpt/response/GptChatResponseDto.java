package com.neuralforge.ai.llm_service.infrastructure.client.gpt.response;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class GptChatResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -2074444378521679773L;

    private List<GptChoice> choices;

    public GptChoice getSingleChoice() {
        return choices.stream()
                .findFirst()
                .orElseThrow();
    }
}
