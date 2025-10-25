package com.neuralforge.ai.llm_service.infrastructure.client.gemin.response;

import com.neuralforge.ai.llm_service.infrastructure.client.gemin.GeminiMessageRole;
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
public class GeminiContent implements Serializable {

    @Serial
    private static final long serialVersionUID = 7827453033026971487L;

    private List<GeminiPart> parts;
    private GeminiMessageRole role;


    public GeminiContent(List<GeminiPart> parts) {
        this.parts = parts;
    }
}
