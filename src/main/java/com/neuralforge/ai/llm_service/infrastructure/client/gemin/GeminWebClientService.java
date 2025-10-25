package com.neuralforge.ai.llm_service.infrastructure.client.gemin;

import com.neuralforge.ai.llm_service.domain.model.LlmType;
import com.neuralforge.ai.llm_service.infrastructure.client.LlmWebClientService;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatResponseDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gemin.request.GeminiChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gemin.response.GeminiChatResponseDto;
import com.neuralforge.ai.llm_service.infrastructure.client.gpt.response.GptChatResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeminWebClientService implements LlmWebClientService {
    private final WebClient webClient;

    @Value("${llm.gemini.key}")
    private String gptApiKey;

    @Override
    public Mono<LlmChatResponseDto> getChatCompletion(LlmChatRequestDto llmChatRequestDto) {
        GeminiChatRequestDto geminiChatRequestDto = GeminiChatRequestDto.from(llmChatRequestDto);
        return webClient.post()
                .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + gptApiKey)
                .bodyValue(geminiChatRequestDto)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (clientResponse -> {
                    return clientResponse.bodyToMono(String.class).flatMap(body -> {
                        log.error("Error Response: {}", body);
                        return Mono.error(new RuntimeException("Error Response: " + body));
                    });
                })).bodyToMono(GeminiChatResponseDto.class)
                .map(LlmChatResponseDto::from);
    }

    @Override
    public LlmType getLlmType() {
        return LlmType.GEMINI;
    }
}
