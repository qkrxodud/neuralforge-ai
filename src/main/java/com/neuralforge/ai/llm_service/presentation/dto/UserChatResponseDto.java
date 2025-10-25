package com.neuralforge.ai.llm_service.presentation.dto;

import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatResponseDto;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.io.Serial;
import java.io.Serializable;

@Slf4j
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserChatResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 3246688050018054100L;

    private String response;

    @Builder
    private UserChatResponseDto(String response) {
        this.response = response;
    }

    public static UserChatResponseDto from(LlmChatResponseDto llmChatResponseDto) {
        return UserChatResponseDto.builder()
                .response(llmChatResponseDto.getLlmResponse())
                .build();
    }
}
