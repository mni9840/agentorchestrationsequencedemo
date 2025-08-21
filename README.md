Allows interacting with OpenAI Model (gpt-4o) for inferencing/prompting using Spring Boot 3.X with Langchain4j framework.
Example shows how to combine the capabilities of multiple AI services/agents to allow LLMs to automate workflow task execution in a agentic system (Agectic AI). Demo utilizes langchain4j-agentic module. It uses an instance of orchestration agent (UntypedAgent) to execute a series of agents in a sequence.

Pre-req:
Java 17
Spring Boot 3.X and Langchain4j framework
Free API key from https://financialmodelingprep.com (for latest stock information-just register in that site)

Steps:
1. Downlaod project from repo.
2. Add OpenAI API key in application.properties. Better to use environment variable and read the value from there. You can get api key from OpenAI web site. 
3. Run Spring Boot application AgentorchestrationsequencedemoApplication.java from IDE or terminal.
4. Access endpoint from postman or browser

In my test from postman this is what I see for invoking http://localhost:8080/orchestrate:

Here's the equivalent Python code for the Java `Calculator` class, including comments and structure that reflect best practices in Python.Looks like model also added some testing to validate the functionalities.

```python
class Calculator:
    """
    A utility class to perform basic arithmetic operations.
    """

    def add(self, a, b):
        """
        Adds two double values.

        :param a: the first double value
        :param b: the second double value
        :return: the sum of a and b
        """
        return a + b

    def subtract(self, a, b):
        """
        Subtracts the second double value from the first.

        :param a: the first double value
        :param b: the second double value
        :return: the result of subtracting b from a
        """
        return a - b

    def multiply(self, a, b):
        """
        Multiplies two double values.

        :param a: the first double value
        :param b: the second double value
        :return: the product of a and b
        """
        return a * b

    def divide(self, a, b):
        """
        Divides the first double value by the second.

        :param a: the dividend
        :param b: the divisor
        :return: the result of division
        :raises ValueError: if the divisor is zero
        """
        if b == 0:
            raise ValueError("Division by zero is not allowed.")
        return a / b


def main():
    """
    Main function for testing the Calculator class.
    """

    calculator = Calculator()

    num1 = 10.0
    num2 = 5.0

    print(f"Addition: {calculator.add(num1, num2)}")
    print(f"Subtraction: {calculator.subtract(num1, num2)}")
    print(f"Multiplication: {calculator.multiply(num1, num2)}")

    try:
        print(f"Division: {calculator.divide(num1, num2)}")
        print(f"Division by Zero: {calculator.divide(num1, 0.0)}")
    except ValueError as e:
        print(f"Error: {e}")


if __name__ == "__main__":
    main()
```

### Key Points:

- The class `Calculator` includes methods for addition, subtraction, multiplication, and division, each operating on two numeric values.
- Python exceptions use the `ValueError` to handle division by zero, which is similar to the Java `IllegalArgumentException`.
- The `main` function demonstrates the use of the `Calculator` class and handles exceptions that may arise from invalid operations, such as division by zero.
- Detailed docstrings are provided for each method to explain its parameters, return values, and potential errors.
- The script is structured to run the `main` function only when executed as a standalone program.


From model response logging we see that the Java class (Calculator) was generated from the first agent as expected per requirements provided. Look at "content" JSON property: 

status code: 200
- headers: [Date: Thu, 21 Aug 2025 17:38:25 GMT], [Content-Type: application/json], [Transfer-Encoding: chunked], [Connection: keep-alive], [access-control-expose-headers: X-Request-ID], [openai-organization: personal-dmk8do], [openai-processing-ms: 7514], [openai-project: proj_EngzpDl7rPXvVQ3SCZ71tXCi], [openai-version: 2020-10-01], [x-envoy-upstream-service-time: 7529], [x-ratelimit-limit-requests: 500], [x-ratelimit-limit-tokens: 30000], [x-ratelimit-remaining-requests: 499], [x-ratelimit-remaining-tokens: 29817], [x-ratelimit-reset-requests: 120ms], [x-ratelimit-reset-tokens: 366ms], [x-request-id: req_5b0685f3a9dd4579b917300cb8acde5b], [cf-cache-status: DYNAMIC], [Set-Cookie: [__cf_bm=2JwW6aPB2fgU_sjZWNkoiWJUPN32rJT_FNtxEKQy520-1755797905-1.0.1.1-YOhk5.L8AGlxVhOdcnbQzpqTVk8OB5kowQy35xffqg513z14aMi5br1An0e5CfZ_Y_4I7FfWk2pap0dCkRmrg.WqoLGpggjDZZzSwfD2JtE; path=/; expires=Thu, 21-Aug-25 18:08:25 GMT; domain=.api.openai.com; HttpOnly; Secure; SameSite=None, _cfuvid=mChanV7NNociM1FXlCOGlA8YS5RD8WxUyRDA9JVRu0s-1755797905384-0.0.1.1-604800000; path=/; domain=.api.openai.com; HttpOnly; Secure; SameSite=None]], [Strict-Transport-Security: max-age=31536000; includeSubDomains; preload], [X-Content-Type-Options: nosniff], [Server: cloudflare], [CF-RAY: 972be73d0aee253f-ORD], [alt-svc: h3=":443"; ma=86400]
- body: {
  "id": "chatcmpl-C73Wr42QUjeSl9eghgtTrQ2MHXj1W",
  "object": "chat.completion",
  "created": 1755797897,
  "model": "gpt-4o-2024-08-06",
  "choices": [
    {
      "index": 0,
      "message": {
        "role": "assistant",
        "content": "Below is a Java class named `Calculator` that includes methods for basic arithmetic operations: addition, subtraction, multiplication, and division. Each method accepts two parameters of type `double` and returns the result as a `double`. The division method appropriately handles division by zero by throwing an `IllegalArgumentException` with a descriptive message. The class and its methods are well-documented with comments.\n\n```java\n/**\n * A utility class to perform basic arithmetic operations.\n */\npublic class Calculator {\n\n    /**\n     * Adds two double values.\n     *\n     * @param a the first double value\n     * @param b the second double value\n     * @return the sum of a and b\n     */\n    public double add(double a, double b) {\n        return a + b;\n    }\n\n    /**\n     * Subtracts the second double value from the first.\n     *\n     * @param a the first double value\n     * @param b the second double value\n     * @return the result of subtracting b from a\n     */\n    public double subtract(double a, double b) {\n        return a - b;\n    }\n\n    /**\n     * Multiplies two double values.\n     *\n     * @param a the first double value\n     * @param b the second double value\n     * @return the product of a and b\n     */\n    public double multiply(double a, double b) {\n        return a * b;\n    }\n\n    /**\n     * Divides the first double value by the second.\n     *\n     * @param a the dividend\n     * @param b the divisor\n     * @return the result of division\n     * @throws IllegalArgumentException if the divisor is zero\n     */\n    public double divide(double a, double b) {\n        if (b == 0) {\n            throw new IllegalArgumentException(\"Division by zero is not allowed.\");\n        }\n        return a / b;\n    }\n\n    /**\n     * Main method for testing the Calculator class.\n     * \n     * @param args command line arguments\n     */\n    public static void main(String[] args) {\n        Calculator calculator = new Calculator();\n\n        double num1 = 10.0;\n        double num2 = 5.0;\n\n        System.out.println(\"Addition: \" + calculator.add(num1, num2));\n        System.out.println(\"Subtraction: \" + calculator.subtract(num1, num2));\n        System.out.println(\"Multiplication: \" + calculator.multiply(num1, num2));\n\n        try {\n            System.out.println(\"Division: \" + calculator.divide(num1, num2));\n            System.out.println(\"Division by Zero: \" + calculator.divide(num1, 0.0));\n        } catch (IllegalArgumentException e) {\n            System.err.println(\"Error: \" + e.getMessage());\n        }\n    }\n}\n```\n\n### Key Points:\n- The class has no state and consists entirely of methods that perform calculations.\n- Each arithmetic method is documented with a brief explanation of its parameters and return value.\n- The `divide` method checks if the divisor is zero and throws an `IllegalArgumentException` with an appropriate message if so, demonstrating error handling.\n- A `main` method is included to demonstrate usage and test the implemented methods.",
        "refusal": null,
        "annotations": []
      },
      "logprobs": null,
      "finish_reason": "stop"
    }
  ],
  "usage": {
    "prompt_tokens": 128,
    "completion_tokens": 667,
    "total_tokens": 795,
    "prompt_tokens_details": {
      "cached_tokens": 0,
      "audio_tokens": 0
    },
    "completion_tokens_details": {
      "reasoning_tokens": 0,
      "audio_tokens": 0,
      "accepted_prediction_tokens": 0,
      "rejected_prediction_tokens": 0
    }
  },
  "service_tier": "default",
  "system_fingerprint": "fp_46bff0e0c8"
}


The second agent also converetd the initial Java Calculator class to a Python class as expexctd. Look at "content" JSON property: 
- status code: 200
- headers: [Date: Thu, 21 Aug 2025 17:38:33 GMT], [Content-Type: application/json], [Transfer-Encoding: chunked], [Connection: keep-alive], [access-control-expose-headers: X-Request-ID], [openai-organization: personal-dmk8do], [openai-processing-ms: 7040], [openai-project: proj_EngzpDl7rPXvVQ3SCZ71tXCi], [openai-version: 2020-10-01], [x-envoy-upstream-service-time: 7150], [x-ratelimit-limit-requests: 500], [x-ratelimit-limit-tokens: 30000], [x-ratelimit-remaining-requests: 499], [x-ratelimit-remaining-tokens: 29178], [x-ratelimit-reset-requests: 120ms], [x-ratelimit-reset-tokens: 1.643s], [x-request-id: req_259a7f304bb34e48a6b088606f2f2735], [cf-cache-status: DYNAMIC], [Set-Cookie: [__cf_bm=58tBodteG45VbTSTXSLDOX8mi.QXFbf43X7L_PJUJHc-1755797913-1.0.1.1-v.YH7z2ld6nm4YMk3ebPuFh0JFPcMU5QuJL9oJKqz6a4emkIitrCTdgkhO7PeQ3Kp4DElB1C3jKQbu6HAciGvbEZxi4ky8FccaSQG2teKZ0; path=/; expires=Thu, 21-Aug-25 18:08:33 GMT; domain=.api.openai.com; HttpOnly; Secure; SameSite=None, _cfuvid=Jl0KBXrl2xMFAxwYJCCbaO4Ec9f_ilEAq6k7bZvtWq8-1755797913632-0.0.1.1-604800000; path=/; domain=.api.openai.com; HttpOnly; Secure; SameSite=None]], [Strict-Transport-Security: max-age=31536000; includeSubDomains; preload], [X-Content-Type-Options: nosniff], [Server: cloudflare], [CF-RAY: 972be76d5deb253f-ORD], [alt-svc: h3=":443"; ma=86400]
- body: {
  "id": "chatcmpl-C73X0HAzNigp2jOXoPqHDsswSpuED",
  "object": "chat.completion",
  "created": 1755797906,
  "model": "gpt-4o-2024-08-06",
  "choices": [
    {
      "index": 0,
      "message": {
        "role": "assistant",
        "content": "Here's the equivalent Python code for the Java `Calculator` class, including comments and structure that reflect best practices in Python:\n\n```python\nclass Calculator:\n    \"\"\"\n    A utility class to perform basic arithmetic operations.\n    \"\"\"\n\n    def add(self, a, b):\n        \"\"\"\n        Adds two double values.\n\n        :param a: the first double value\n        :param b: the second double value\n        :return: the sum of a and b\n        \"\"\"\n        return a + b\n\n    def subtract(self, a, b):\n        \"\"\"\n        Subtracts the second double value from the first.\n\n        :param a: the first double value\n        :param b: the second double value\n        :return: the result of subtracting b from a\n        \"\"\"\n        return a - b\n\n    def multiply(self, a, b):\n        \"\"\"\n        Multiplies two double values.\n\n        :param a: the first double value\n        :param b: the second double value\n        :return: the product of a and b\n        \"\"\"\n        return a * b\n\n    def divide(self, a, b):\n        \"\"\"\n        Divides the first double value by the second.\n\n        :param a: the dividend\n        :param b: the divisor\n        :return: the result of division\n        :raises ValueError: if the divisor is zero\n        \"\"\"\n        if b == 0:\n            raise ValueError(\"Division by zero is not allowed.\")\n        return a / b\n\n\ndef main():\n    \"\"\"\n    Main function for testing the Calculator class.\n    \"\"\"\n\n    calculator = Calculator()\n\n    num1 = 10.0\n    num2 = 5.0\n\n    print(f\"Addition: {calculator.add(num1, num2)}\")\n    print(f\"Subtraction: {calculator.subtract(num1, num2)}\")\n    print(f\"Multiplication: {calculator.multiply(num1, num2)}\")\n\n    try:\n        print(f\"Division: {calculator.divide(num1, num2)}\")\n        print(f\"Division by Zero: {calculator.divide(num1, 0.0)}\")\n    except ValueError as e:\n        print(f\"Error: {e}\")\n\n\nif __name__ == \"__main__\":\n    main()\n```\n\n### Key Points:\n\n- The class `Calculator` includes methods for addition, subtraction, multiplication, and division, each operating on two numeric values.\n- Python exceptions use the `ValueError` to handle division by zero, which is similar to the Java `IllegalArgumentException`.\n- The `main` function demonstrates the use of the `Calculator` class and handles exceptions that may arise from invalid operations, such as division by zero.\n- Detailed docstrings are provided for each method to explain its parameters, return values, and potential errors.\n- The script is structured to run the `main` function only when executed as a standalone program.",
        "refusal": null,
        "annotations": []
      },
      "logprobs": null,
      "finish_reason": "stop"
    }
  ],
  "usage": {
    "prompt_tokens": 714,
    "completion_tokens": 593,
    "total_tokens": 1307,
    "prompt_tokens_details": {
      "cached_tokens": 0,
      "audio_tokens": 0
    },
    "completion_tokens_details": {
      "reasoning_tokens": 0,
      "audio_tokens": 0,
      "accepted_prediction_tokens": 0,
      "rejected_prediction_tokens": 0
    }
  },
  "service_tier": "default",
  "system_fingerprint": "fp_46bff0e0c8"
}

