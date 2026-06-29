package com.supraj.ai.ai;

public class OpenAIService implements AIService {

    @Override
    public String generateTestCases(String prompt) {

        // Placeholder until real OpenAI integration is added
        throw new UnsupportedOperationException(
                "OpenAI integration is not implemented yet. "
                + "Set ai.provider=mock in config.properties."
        );
    }
}