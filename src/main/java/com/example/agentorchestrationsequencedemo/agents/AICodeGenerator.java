package com.example.agentorchestrationsequencedemo.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface AICodeGenerator {
    @UserMessage("""
            You are an experienced developer.
            Generate Java code for the given requirements.
            Requirements: {{requirements}}
            The code should be well-structured and follow best practices.
            The code should include necessary imports and comments.
            """)
    @Agent(outputName = "generatedjavacode", description = "Generate Java code based on given requirements")
    String generateCode(@V("requirements") String requirements);
}
