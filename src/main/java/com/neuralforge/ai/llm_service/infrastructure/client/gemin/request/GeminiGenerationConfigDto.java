package com.neuralforge.ai.llm_service.infrastructure.client.gemin.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;


@AllArgsConstructor
@Getter
public class GeminiGenerationConfigDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 2610052030781615702L;
    private String responseMimeType;

    public GeminiGenerationConfigDto() {
        this.responseMimeType = "application/json";
    }
}
