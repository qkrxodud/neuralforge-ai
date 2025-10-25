package com.neuralforge.ai.llm_service.infrastructure.client.gpt.request;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class GptResponseFormat implements Serializable {
    @Serial
    private static final long serialVersionUID = -3165909468553007036L;

    private String type;
}
