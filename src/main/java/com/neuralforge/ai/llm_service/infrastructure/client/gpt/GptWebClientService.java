package com.neuralforge.ai.llm_service.infrastructure.client.gpt.service;

import com.neuralforge.ai.llm_service.domain.model.LlmType;
import com.neuralforge.ai.llm_service.infrastructure.client.LlmWebClientService;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatResponseDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gpt.request.GptChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gpt.response.GptChatResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class GptWebClientService implements LlmWebClientService {
    private final WebClient webClient;
    @Value("${llm.gpt.key}")
    private String gptApiKey;

    @Override
    public Mono<LlmChatResponseDto> getChatCompletion(LlmChatRequestDto llmChatRequestDto) {
        GptChatRequestDto gptChatRequestDto = GptChatRequestDto.from(llmChatRequestDto);
        return webClient.post()
                .uri("https://api.openai.com/v1/chat/completions")
                .header("Authorization", "Bearer " + gptApiKey)
                .bodyValue(gptChatRequestDto)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);
                        return Mono.error(new RuntimeException("Error Response: " + body));
                    });
                })).bodyToMono(GptChatResponseDto.class)
                .map(LlmChatResponseDto::from);

    }

    @Override
    public LlmType getLlmType() {
        return LlmType.GPT;
    }
}
