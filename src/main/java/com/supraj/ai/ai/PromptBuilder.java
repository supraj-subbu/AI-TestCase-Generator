package com.supraj.ai.ai;

import com.supraj.ai.model.JiraStory;

public class PromptBuilder {

    public String buildPrompt(JiraStory story) {

        StringBuilder prompt = new StringBuilder();

        prompt.append("""
You are a Senior QA Automation Lead with 15+ years of experience.

Your responsibility is to analyze the Jira User Story thoroughly and generate comprehensive, production-ready manual test cases.

Generate ALL possible scenarios including:

• Positive Scenarios
• Negative Scenarios
• Boundary Value Analysis
• Equivalence Partitioning
• Validation Scenarios
• UI Validation
• Functional Testing
• Business Rule Validation
• Field Validation
• Backend Validation
• Database Validation (where applicable)
• API Validation (where applicable)
• Error Handling
• Security Testing
• Authorization
• Authentication
• Session Management
• Cross Browser considerations
• Cross Platform considerations
• Performance related validations (if applicable)

Do NOT generate duplicate test cases.

Generate maximum possible test coverage.

Use QA best practices.

""");

        prompt.append("\n=====================================================\n");
        prompt.append("USER STORY\n");
        prompt.append("=====================================================\n\n");

        prompt.append("Summary:\n");
        prompt.append(story.getSummary());

        prompt.append("\n\nDescription:\n");
        prompt.append(story.getDescription());

        prompt.append("""




=====================================================
OUTPUT FORMAT
=====================================================

For EVERY test case use EXACTLY this format.

TC001

Category:
Positive

Title:
Verify successful login using valid credentials

Precondition:
Registered user exists

Test Data:
Email=user@test.com
Password=Password123

Steps:
1. Open Login page
2. Enter valid Email
3. Enter valid Password
4. Click Login

Expected Result:
User should successfully login.

Priority:
High

Severity:
Critical

------------------------------------

Generate as many test cases as possible.

Never skip fields.

Do not include explanations.

Only return test cases.
""");

        return prompt.toString();
    }

}