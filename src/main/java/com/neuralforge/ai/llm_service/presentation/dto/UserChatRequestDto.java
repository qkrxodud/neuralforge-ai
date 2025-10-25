package com.neuralforge.ai.llm_service.presentation.dto;

import com.neuralforge.ai.llm_service.domain.model.LlmModel;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Getter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class UserChatRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -8699132240659215997L;

    private String requests;
    private LlmModel llmModel;
}
