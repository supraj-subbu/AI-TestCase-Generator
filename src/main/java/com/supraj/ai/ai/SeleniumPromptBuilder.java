package com.supraj.ai.ai;

import java.util.List;

import com.supraj.ai.model.TestCase;

public class SeleniumPromptBuilder {

    public String buildPrompt(List<TestCase> testCases) {

        StringBuilder prompt = new StringBuilder();

        prompt.append("You are a Senior QA Automation Engineer.\n\n");

        prompt.append("Generate Selenium automation in Java.\n");

        prompt.append("Requirements:\n");
        prompt.append("- Java 21\n");
        prompt.append("- Selenium 4\n");
        prompt.append("- TestNG\n");
        prompt.append("- ChromeDriver\n");
        prompt.append("- One Java class only\n");
        prompt.append("- Generate executable code only\n");
        prompt.append("- Do NOT use markdown\n");
        prompt.append("- Do NOT explain anything\n\n");

        prompt.append("Manual Test Cases:\n\n");

        for (TestCase tc : testCases) {

            prompt.append("Test Case ID: ")
                  .append(tc.getId())
                  .append("\n");

            prompt.append("Title: ")
                  .append(tc.getTitle())
                  .append("\n");

            prompt.append("Precondition: ")
                  .append(tc.getPrecondition())
                  .append("\n");

            prompt.append("Steps:\n");

            if (tc.getSteps() != null) {

                int i = 1;

                for (String step : tc.getSteps()) {

                    prompt.append(i++)
                          .append(". ")
                          .append(step)
                          .append("\n");
                }
            }

            prompt.append("Expected Result: ")
                  .append(tc.getExpectedResult())
                  .append("\n\n");
        }

        return prompt.toString();
    }
}