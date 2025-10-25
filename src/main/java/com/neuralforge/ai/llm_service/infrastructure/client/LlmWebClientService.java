package com.neuralforge.ai.llm_service.infrastructure.client;

import com.neuralforge.ai.llm_service.domain.model.LlmType;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatResponseDto;
import reactor.core.publisher.Mono;

public interface LlmWebClientService {
    Mono<LlmChatResponseDto> getChatCompletion(LlmChatRequestDto llmChatRequestDto);
    LlmType getLlmType();
}
