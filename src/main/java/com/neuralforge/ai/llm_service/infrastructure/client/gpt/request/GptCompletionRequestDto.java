package com.neuralforge.ai.llm_service.infrastructure.client.gpt.request;

import com.neuralforge.ai.llm_service.infrastructure.client.gpt.GptMessageRole;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Getter
public class GptCompletionRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1335500669037613723L;

    private GptMessageRole role;
    private String content;
}
