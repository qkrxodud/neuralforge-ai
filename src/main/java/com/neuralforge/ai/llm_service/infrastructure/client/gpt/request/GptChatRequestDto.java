package com.neuralforge.ai.llm_service.infrastructure.client.gpt.request;

import com.neuralforge.ai.llm_service.domain.model.LlmModel;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gpt.GptMessageRole;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class GptChatRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 3823810012859837327L;

    private List<GptCompletionRequestDto> message;
    private LlmModel model;
    private Boolean stream;
    private GptResponseFormat response_format;


    @Builder
    public GptChatRequestDto(List<GptCompletionRequestDto> message, LlmModel model, Boolean stream, GptResponseFormat response_format) {
        this.message = message;
        this.model = model;
        this.stream = stream;
        this.response_format = response_format;
    }

    public static GptChatRequestDto from(LlmChatRequestDto llmChatRequestDto) {
        List<GptCompletionRequestDto> gptCompletionRequestDtos = List.of(
                new GptCompletionRequestDto(GptMessageRole.SYSTEM, llmChatRequestDto.getSystemPrompt()),
                new GptCompletionRequestDto(GptMessageRole.USER, llmChatRequestDto.getUserRequest())
        );

        return GptChatRequestDto.builder()
                .response_format(llmChatRequestDto.getUserJsonFormat())
                .message(gptCompletionRequestDtos)
                .model(llmChatRequestDto.getLlmModel())
                .build();
    }
}
