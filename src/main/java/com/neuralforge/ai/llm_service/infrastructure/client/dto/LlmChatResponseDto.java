package com.neuralforge.ai.llm_service.infrastructure.client.dto;

import com.neuralforge.ai.llm_service.infrastructure.client.gemin.response.GeminiChatResponseDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gpt.response.GptChatResponseDto;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.Serial;
import java.io.Serializable;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class LlmChatResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 8738037275043510842L;

    private String llmResponse;

    @Builder
    private LlmChatResponseDto(String llmResponse) {
        this.llmResponse = llmResponse;
    }

    public static LlmChatResponseDto from(GptChatResponseDto gptChatResponseDto) {
        return LlmChatResponseDto.builder()
                .llmResponse(gptChatResponseDto.getSingleChoice()
                        .getMessage()
                        .getContent())
                .build();
    }

    public static LlmChatResponseDto from(GeminiChatResponseDto geminiChatResponseDto) {
        return LlmChatResponseDto.builder()
                .llmResponse(geminiChatResponseDto.getSingleText())
                .build();
    }
}
