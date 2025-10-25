package com.neuralforge.ai.llm_service.presentation.controller;

import com.neuralforge.ai.llm_service.application.service.chat.UserChatService;
import com.neuralforge.ai.llm_service.presentation.dto.UserChatRequestDto;
import com.neuralforge.ai.llm_service.presentation.dto.UserChatResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/chat")
public class UserChatController {

    private final UserChatService userChatService;

    @PostMapping("/oneshot")
    public Mono<UserChatResponseDto> oneshot(@RequestBody UserChatRequestDto  userChatRequestDto) {
        return userChatService.getOneShotChat(userChatRequestDto);
    }
}
