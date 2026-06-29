package com.supraj.ai.ai;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.supraj.ai.dto.gemini.GeminiResponse;import com.fasterxml.jackson.databind.ObjectMapper;
import com.supraj.ai.config.Config;

public class GeminiAIService implements AIService {

    private static final Logger logger =
            LoggerFactory.getLogger(GeminiAIService.class);

    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String generateTestCases(String prompt) {

        String apiKey = Config.get("gemini.api.key");
        String model = Config.get("gemini.model");

        if (model == null || model.isBlank()) {
            model = "gemini-2.5-flash";
        }

        if (apiKey == null || apiKey.isBlank()) {
            throw new RuntimeException(
                    "Gemini API Key not found in config.properties");
        }

        try {

            HttpClient client = HttpClient.newHttpClient();

            String requestBody =
                    "{"
                    + "\"contents\":["
                    + "{"
                    + "\"parts\":["
                    + "{"
                    + "\"text\":"
                    + mapper.writeValueAsString(prompt)
                    + "}"
                    + "]"
                    + "}"
                    + "]"
                    + "}";

            String url =
                    "https://generativelanguage.googleapis.com/v1beta/models/"
                            + model
                            + ":generateContent?key="
                            + apiKey;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("GeminiResponse-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            logger.info("Sending request to Gemini...");

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            logger.info("Gemini Response Code: {}",
                    response.statusCode());

            if (response.statusCode() != 200) {

                logger.error(response.body());

                throw new RuntimeException(
                        "Gemini API Error : "
                                + response.statusCode());
            }

            GeminiResponse geminiResponse =
        mapper.readValue(
                response.body(),
                GeminiResponse.class);

return geminiResponse
        .getCandidates()
        .get(0)
        .getContent()
        .getParts()
        .get(0)
        .getText();

        } catch (IOException | InterruptedException e) {

            logger.error("Error calling Gemini API", e);

            throw new RuntimeException(e);
        }
    }
}