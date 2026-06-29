package com.supraj.ai.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class TestCase {

    private String id;
    private String title;
    private String precondition;
    private List<String> steps;
    private String expectedResult;
    private String priority;
    private String category;
    private String severity;
    private String testData;

    public TestCase() {
    }

    public TestCase(String id,
                    String title,
                    String precondition,
                    List<String> steps,
                    String expectedResult,
                    String priority) {

        this.id = id;
        this.title = title;
        this.precondition = precondition;
        this.steps = steps;
        this.expectedResult = expectedResult;
        this.priority = priority;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPrecondition() {
        return precondition;
    }

    public void setPrecondition(String precondition) {
        this.precondition = precondition;
    }

    public List<String> getSteps() {
        return steps;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }

    public String getExpectedResult() {
        return expectedResult;
    }

    public void setExpectedResult(String expectedResult) {
        this.expectedResult = expectedResult;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {

        StringBuilder builder = new StringBuilder();

        if (steps != null) {
            for (String step : steps) {
                builder.append(step).append("\n");
            }
        }

        return "\n=============================="
                + "\nTest Case ID : " + id
                + "\nCategory : " + category
                + "\nTitle : " + title
                + "\nPrecondition : " + precondition
                + "\nTest Data : " + testData
                + "\nSteps :\n" + builder
                + "\nExpected Result : " + expectedResult
                + "\nPriority : " + priority
                + "\nSeverity : " + severity
                + "\n==============================";
    }
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTestData() {
        return testData;
    }

    public void setTestData(String testData) {
        this.testData = testData;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

	
}