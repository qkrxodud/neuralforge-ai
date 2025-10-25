package com.neuralforge.ai.llm_service.infrastructure.client.dto;

import com.neuralforge.ai.llm_service.domain.model.LlmModel;
import com.neuralforge.ai.llm_service.infrastructure.client.gemin.request.GeminiGenerationConfigDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gpt.request.GptResponseFormat;
import com.neuralforge.ai.llm_service.presentation.dto.UserChatRequestDto;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.Optional;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class LlmChatRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -7964244897039495761L;

    private String userRequest;
    /*
    systemPrompt가 userRequest에 포함되는 내용보다 높은 강제성과, 우선순위를 갖는다.
     */
    private String systemPrompt;
    private boolean useJson;
    private LlmModel llmModel;


    @Builder
    private LlmChatRequestDto(String userRequest, String systemPrompt, Boolean useJson, LlmModel llmModel) {
        this.userRequest = userRequest;
        this.systemPrompt = systemPrompt;
        this.useJson = useJson;
        this.llmModel = llmModel;
    }

    public static LlmChatRequestDto from(UserChatRequestDto userChatRequestDto, String systemPrompt) {
        return LlmChatRequestDto.builder()
                .userRequest(userChatRequestDto.getRequests())
                .systemPrompt(systemPrompt)
                .useJson(false)
                .llmModel(userChatRequestDto.getLlmModel())
                .build();
    }

    public GptResponseFormat getUserJsonFormat() {
        if (useJson) {
            return new GptResponseFormat("json_object");
        }
        return null;
    }

    public GeminiGenerationConfigDto getGeminiGenerationConfigDto() {
        if (useJson) {
            return new GeminiGenerationConfigDto();
        }
        return null;
    }
}
