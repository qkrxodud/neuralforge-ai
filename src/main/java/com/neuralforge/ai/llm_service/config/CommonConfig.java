package com.neuralforge.ai.llm_service.config;

import com.neuralforge.ai.llm_service.domain.model.LlmType;
import com.neuralforge.ai.llm_service.infrastructure.client.LlmWebClientService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
public class CommonConfig {

    @Bean
    public Map<LlmType, LlmWebClientService> getLlmWebClientServiceMap(List<LlmWebClientService> llmWebClientServiceList) {
        return llmWebClientServiceList.stream()
                .collect(Collectors.toMap(LlmWebClientService::getLlmType, Function.identity()));
    }
}
