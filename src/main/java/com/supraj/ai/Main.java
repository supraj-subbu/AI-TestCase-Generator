package com.supraj.ai;

import java.util.List;


import com.supraj.ai.ai.AIService;
import com.supraj.ai.ai.AIServiceFactory;
import com.supraj.ai.ai.PromptBuilder;
import com.supraj.ai.ai.SeleniumPromptBuilder;
import com.supraj.ai.export.ExcelExporter;
import com.supraj.ai.generator.SeleniumFileWriter;
import com.supraj.ai.jira.JiraService;
import com.supraj.ai.model.JiraStory;
import com.supraj.ai.model.TestCase;
import com.supraj.ai.parser.TestCaseParser;

public class Main {

    public static void main(String[] args) {

        try {

            // ==========================================
            // STEP 1 : Fetch Jira Story
            // ==========================================

            JiraService jiraService = new JiraService();
            JiraStory story = jiraService.getStory("SCRUM-1");

            System.out.println("========== JIRA STORY ==========");
            System.out.println("Issue Key : " + story.getKey());
            System.out.println("Summary   : " + story.getSummary());
            System.out.println("Description:\n" + story.getDescription());

            // ==========================================
            // STEP 2 : Build Prompt
            // ==========================================

            PromptBuilder promptBuilder = new PromptBuilder();
            String prompt = promptBuilder.buildPrompt(story);

            System.out.println("\n========== PROMPT SENT TO GEMINI ==========");
            System.out.println(prompt);

            // ==========================================
            // STEP 3 : Generate Manual Test Cases
            // ==========================================

            AIService aiService = AIServiceFactory.getAIService();

            String aiResponse = aiService.generateTestCases(prompt);

            System.out.println("\n========== GEMINI RESPONSE ==========");
            System.out.println(aiResponse);

         // STEP 4 : Parse AI Response

            TestCaseParser parser = new TestCaseParser();

            List<TestCase> testCases = parser.parse(aiResponse);

            // ==========================================
            // STEP 6 : Display Test Cases
            // ==========================================

            System.out.println("\n========== GENERATED TEST CASES ==========");

            for (TestCase tc : testCases) {
                System.out.println(tc);
            }

            // ==========================================
            // STEP 7 : Export Excel
            // ==========================================

            ExcelExporter exporter = new ExcelExporter();
            exporter.export(testCases);

            // ==========================================
            // STEP 8 : Build Selenium Prompt
            // ==========================================

            SeleniumPromptBuilder seleniumPromptBuilder =
                    new SeleniumPromptBuilder();

            String seleniumPrompt =
                    seleniumPromptBuilder.buildPrompt(testCases);

            System.out.println("\n========== SELENIUM PROMPT ==========");
            System.out.println(seleniumPrompt);

            // ==========================================
            // STEP 9 : Generate Selenium Code
            // ==========================================

            String seleniumCode =
                    aiService.generateTestCases(seleniumPrompt);

            System.out.println("\n========== AI GENERATED SELENIUM ==========");
            System.out.println(seleniumCode);

            // ==========================================
            // STEP 10 : Save Selenium Code
            // ==========================================

            SeleniumFileWriter fileWriter =
                    new SeleniumFileWriter();

            fileWriter.save(seleniumCode);

            System.out.println("\n========== PROCESS COMPLETED ==========");

        } catch (Exception e) {

            System.out.println("\n========== ERROR ==========");
            e.printStackTrace();
        }
    }
}