package com.neuralforge.ai.llm_service.application.service.chat;

import com.neuralforge.ai.llm_service.domain.model.LlmType;
import com.neuralforge.ai.llm_service.infrastructure.client.LlmWebClientService;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatRequestDto;
import com.neuralforge.ai.llm_service.infrastructure.client.dto.LlmChatResponseDto;
import com.neuralforge.ai.llm_service.presentation.dto.UserChatRequestDto;
import com.neuralforge.ai.llm_service.presentation.dto.UserChatResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserChatServiceImpl implements UserChatService{
    private final Map<LlmType, LlmWebClientService> llmWebClientServiceMap;

    @Override
    public Mono<UserChatResponseDto> getOneShotChat(UserChatRequestDto userChatRequestDto) {
        return Mono.defer(() -> {
            LlmChatRequestDto llmChatRequestDto = LlmChatRequestDto.from(userChatRequestDto, "요청에 적절히 응답해주세요.");
            Mono<LlmChatResponseDto> chatCompletion = llmWebClientServiceMap.get(userChatRequestDto.getLlmModel().getLlmType())
                    .getChatCompletion(llmChatRequestDto);

            return chatCompletion.map(UserChatResponseDto::from);
        });
    }
}
