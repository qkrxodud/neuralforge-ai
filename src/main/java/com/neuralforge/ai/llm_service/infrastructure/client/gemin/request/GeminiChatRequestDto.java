package com.neuralforge.ai.llm_service.infrastructure.client.gemin.request;

import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gemin.GeminiMessageRole;
import com.neuralforge.ai.llm_service.infrastructure.client.gemin.response.GeminiContent;
import com.neuralforge.ai.llm_service.infrastructure.client.gemin.response.GeminiPart;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@NoArgsConstructor
@Getter
public class GeminiChatRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -6509492912455943297L;

    private List<GeminiContent> contents;
    private GeminiContent systemInstruction;
    private GeminiGenerationConfigDto generationConfig;

    @Builder
    private GeminiChatRequestDto(List<GeminiContent> contents, GeminiContent systemInstruction, GeminiGenerationConfigDto generationConfig) {
        this.contents = contents;
        this.systemInstruction = systemInstruction;
        this.generationConfig = generationConfig;
    }

    public static GeminiChatRequestDto from(LlmChatRequestDto llmChatRequestDto) {
        return GeminiChatRequestDto.builder()
                .contents(List.of(new GeminiContent(List.of(new GeminiPart(llmChatRequestDto.getUserRequest())),GeminiMessageRole.USER)))
                .systemInstruction(new GeminiContent(List.of(new GeminiPart(llmChatRequestDto.getUserRequest()))))
                .generationConfig(llmChatRequestDto.getGeminiGenerationConfigDto())
                .build();
    }
}
