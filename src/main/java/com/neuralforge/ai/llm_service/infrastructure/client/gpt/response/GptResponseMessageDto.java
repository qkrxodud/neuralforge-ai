package com.neuralforge.ai.llm_service.infrastructure.client.gpt.response;


import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class GptResponseMessageDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 6785053887342706027L;

    private String content;
}
