package com.neuralforge.ai.llm_service.infrastructure.client.gemin.request;

import com.neuralforge.ai.llm_service.infrastructure.client.gemin.GeminiMessageRole;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Getter
public class GeminiCompletionRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1235500669037613723L;

    private GeminiMessageRole role;
    private String content;

    public GeminiCompletionRequestDto(String content) {
        this.content = content;
    }
}
