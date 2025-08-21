package com.example.agentorchestrationsequencedemo.resource;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.langchain4j.agentic.UntypedAgent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@AllArgsConstructor
@Slf4j
public class ChatResource {
    private final UntypedAgent orchestratingAgent;
    private final String requirements = """
            Create a Java class named 'Calculator' that includes methods for basic arithmetic operations: addition, subtraction, multiplication, and division.
            Each method should accept two parameters of type double and return the result as a double.
            Ensure that the division method handles division by zero appropriately by throwing an IllegalArgumentException with a descriptive message.
            The class should be well-documented with comments explaining the purpose of each method and any important implementation details.
            """;

    @GetMapping("/orchestrate")
    public String orchestrateAgents() {
        log.info("Triggering workflow");
        Map<String, Object> inputs = Map.of("requirements", requirements);
        return (String) orchestratingAgent.invoke(inputs);
    }         
    
}
