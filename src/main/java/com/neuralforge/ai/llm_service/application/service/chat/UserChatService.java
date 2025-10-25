package com.neuralforge.ai.llm_service.application.service.chat;

import com.neuralforge.ai.llm_service.presentation.dto.UserChatRequestDto;
import com.neuralforge.ai.llm_service.presentation.dto.UserChatResponseDto;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Mono;

public interface UserChatService {
    Mono<UserChatResponseDto> getOneShotChat(@RequestBody UserChatRequestDto userChatRequestDto);
}
