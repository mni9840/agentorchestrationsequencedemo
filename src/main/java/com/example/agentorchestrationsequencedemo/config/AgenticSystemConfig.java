package com.example.agentorchestrationsequencedemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import com.example.agentorchestrationsequencedemo.agents.AICodeGenerator;
import com.example.agentorchestrationsequencedemo.agents.AICodeConverter;

import dev.langchain4j.agentic.AgenticServices;
import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
@AllArgsConstructor
public class AgenticSystemConfig {
    private final Environment environment;

    @Bean
    public ChatModel chatModel() {
        log.info("Initializing OpenAiChatModel");
        ChatModel chatModel = OpenAiChatModel.builder()
        .apiKey(environment.getProperty("open-ai.api.key"))
        .modelName(environment.getProperty("open-ai.chat.model.name"))
        .logRequests(true)
        .logResponses(true)
        .build();
        log.info("OpenAiChatModel initialized successfully");
        return chatModel;
    }

    @Bean
    public AICodeGenerator aiCodeGenerator() {
        log.info("Initializing AICodeGenerator");
        AICodeGenerator agent = AgenticServices
        .agentBuilder(AICodeGenerator.class)
        .chatModel(chatModel())
        .build();
        
        log.info("AICodeGenerator initialized successfully");
        return agent;   
    }

    @Bean
    public AICodeConverter aiCodeConverter() {
        log.info("Initializing AICodeConverter");
        AICodeConverter agent = AgenticServices
        .agentBuilder(AICodeConverter.class)
        .chatModel(chatModel())
        .build();
        
        log.info("AICodeConverter initialized successfully");
        return agent;   
    }

    @Bean
    public UntypedAgent orchestratingAgent() {
        log.info("Initializing orchestratingAgent");
        UntypedAgent orchestratingAgent = AgenticServices
        .sequenceBuilder()
        .subAgents(aiCodeGenerator(), aiCodeConverter())
        .outputName("generatedpythoncode")
        .build();

        log.info("orchestratingAgent initialized successfully");
        return orchestratingAgent;
    }
}
