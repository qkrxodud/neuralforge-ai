package com.neuralforge.ai.llm_service.infrastructure.client.gemin.response;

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
public class GeminiChatResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = -2130002528628471356L;

    private List<GeminiCandidate> candidates;

    public String getSingleText() {
        return candidates.stream()
                .findFirst()
                .flatMap(candidate -> candidate.getContent()
                        .getParts()
                        .stream()
                        .findFirst()
                        .map(part -> part.getText()))
                .orElseThrow();
    }
}
