package com.supraj.ai.parser;

import java.util.ArrayList;
import java.util.List;

import com.supraj.ai.model.TestCase;

public class TestCaseParser {

    public List<TestCase> parse(String aiResponse) {

        List<TestCase> testCases = new ArrayList<>();

        String[] blocks = aiResponse.split("------------------------------------");

        for (String block : blocks) {

            if (block.trim().isEmpty()) {
                continue;
            }

            TestCase tc = new TestCase();

            String[] lines = block.split("\\r?\\n");

            String currentField = "";

            List<String> steps = new ArrayList<>();

            for (String line : lines) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                // Test Case ID
                if (line.startsWith("TC")) {
                    tc.setId(line);
                    continue;
                }

                // Section Headers
                if (line.equalsIgnoreCase("Category:")) {
                    currentField = "category";
                    continue;
                }

                if (line.equalsIgnoreCase("Title:")) {
                    currentField = "title";
                    continue;
                }

                if (line.equalsIgnoreCase("Precondition:")
                        || line.equalsIgnoreCase("Preconditions:")) {
                    currentField = "precondition";
                    continue;
                }

                if (line.equalsIgnoreCase("Test Data:")) {
                    currentField = "testdata";
                    continue;
                }

                if (line.equalsIgnoreCase("Steps:")
                        || line.equalsIgnoreCase("Test Steps:")) {
                    currentField = "steps";
                    continue;
                }

                if (line.equalsIgnoreCase("Expected Result:")) {
                    currentField = "expected";
                    continue;
                }

                if (line.equalsIgnoreCase("Priority:")) {
                    currentField = "priority";
                    continue;
                }

                if (line.equalsIgnoreCase("Severity:")) {
                    currentField = "severity";
                    continue;
                }

                switch (currentField) {

                    case "category":
                        tc.setCategory(line);
                        break;

                    case "title":
                        tc.setTitle(line);
                        break;

                    case "precondition":
                        tc.setPrecondition(line);
                        break;

                    case "testdata":
                        tc.setTestData(line);
                        break;

                    case "steps":
                        steps.add(line);
                        break;

                    case "expected":
                        tc.setExpectedResult(line);
                        break;

                    case "priority":
                        tc.setPriority(line);
                        break;

                    case "severity":
                        tc.setSeverity(line);
                        break;
                }
            }

            tc.setSteps(steps);

            testCases.add(tc);
        }

        return testCases;
    }
}