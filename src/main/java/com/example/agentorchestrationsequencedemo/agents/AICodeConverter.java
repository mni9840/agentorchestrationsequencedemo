package com.example.agentorchestrationsequencedemo.agents;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface AICodeConverter {
    @UserMessage("""
            You are an experienced Python developer.
            Generate Python code for the given Java code.
            Java code: {{generatedjavacode}}
            The code should be well-structured and follow best practices.
            The code should include necessary imports and comments.
            """)
    @Agent(outputName= "generatedpythoncode", description= "Generate Python code the given Java code")
    String generateUnitTests(@V("generatedjavacode") String generatedjavacode);
}
