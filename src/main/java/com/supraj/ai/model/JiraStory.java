package com.supraj.ai.model;

public class JiraStory {

    private String key;
    private String summary;
    private String description;

    public JiraStory() {
    }

    public JiraStory(String key, String summary, String description) {
        this.key = key;
        this.summary = summary;
        this.description = description;
    }

    // Getters and Setters

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "JiraStory {" +
                "\nKey = " + key +
                "\nSummary = " + summary +
                "\nDescription = " + description +
                "\n}";
    }
}