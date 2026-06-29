package com.supraj.ai.jira;

import static io.restassured.RestAssured.given;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.supraj.ai.config.Config;
import com.supraj.ai.dto.IssueResponse;
import com.supraj.ai.model.JiraStory;
import com.supraj.ai.parser.ADFParser;

import io.restassured.response.Response;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JiraService {

    private static final Logger logger =
            LoggerFactory.getLogger(JiraService.class);

    /**
     * Calls Jira REST API and returns the raw HTTP response.
     */
    public Response getIssue(String issueKey) {

        String baseUrl = Config.get("jira.url");
        String email = Config.get("jira.email");
        String token = Config.get("jira.token");

        logger.info("Fetching Jira Issue: {}", issueKey);

        Response response = given()
                .auth()
                .preemptive()
                .basic(email, token)
                .header("Accept", "application/json")
                .when()
                .get(baseUrl + "/rest/api/3/issue/" + issueKey);

        logger.info("Jira Response Status: {}", response.getStatusCode());

        return response;
    }

    /**
     * Fetches Jira issue and converts it into JiraStory.
     */
    public JiraStory getStory(String issueKey) {

        try {

            Response response = getIssue(issueKey);

            if (response.getStatusCode() != 200) {

                logger.error("Failed to fetch Jira Issue. Status Code: {}",
                        response.getStatusCode());

                throw new RuntimeException(
                        "Failed to fetch Jira issue. Status Code: "
                                + response.getStatusCode());
            }

            logger.info("Mapping Jira JSON to DTO...");

            ObjectMapper mapper = new ObjectMapper();
            mapper.configure(
                    DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES,
                    false);

            IssueResponse issue = mapper.readValue(
                    response.getBody().asString(),
                    IssueResponse.class);

            JiraStory story = new JiraStory();

            story.setKey(issue.getKey());
            story.setSummary(issue.getFields().getSummary());

            logger.info("Parsing Atlassian Document Format (ADF)...");

            story.setDescription(
                    ADFParser.parse(
                            issue.getFields().getDescription()
                    )
            );

            logger.info("Successfully fetched Jira Story: {}", issue.getKey());

            return story;

        } catch (Exception e) {

            logger.error("Error while fetching Jira Story", e);

            throw new RuntimeException(e);
        }
    }
}