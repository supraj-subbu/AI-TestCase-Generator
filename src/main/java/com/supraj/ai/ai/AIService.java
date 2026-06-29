package com.supraj.ai.ai;

public interface AIService {

    /**
     * Generates manual test cases from a prompt.
     *
     * @param prompt
     * @return AI response
     */
    String generateTestCases(String prompt);

}