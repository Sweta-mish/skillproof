package com.skillproof.backend.job.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.skillproof.backend.job.dto.LlmSkillExtractionResult;
import org.springframework.stereotype.Service;

@Service
public class JobExtractionService {

    private final OpenAIClient openAIClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public JobExtractionService(OpenAIClient openAIClient) {
        this.openAIClient = openAIClient;
    }

    public LlmSkillExtractionResult extractSkills(String jobDescriptionText) {
        String systemPrompt = """
                You are a technical recruiter assistant. Extract skill requirements from the job description.
                Only extract skills relevant to software engineering roles.
                For each skill, determine importance (CRITICAL, HIGH, MEDIUM, LOW),
                required proficiency level (BASIC, INTERMEDIATE, ADVANCED),
                whether it is mandatory or preferred, and any explicit experience
                requirement mentioned in the text (e.g. "3+ years"), or null if none is stated.
                Also identify the target role title.
                Respond with ONLY valid JSON matching this exact shape, no other text:
                {
                  "targetRole": "string",
                  "skills": [
                    {
                      "skillName": "string",
                      "category": "string",
                      "importance": "CRITICAL | HIGH | MEDIUM | LOW",
                      "requiredLevel": "BASIC | INTERMEDIATE | ADVANCED",
                      "mandatory": true,
                      "explicitExperience": "string or null"
                    }
                  ]
                }
                """;

        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .model("gemini-flash-latest")
                .addSystemMessage(systemPrompt)
                .addUserMessage(jobDescriptionText)
                .build();

        ChatCompletion completion = openAIClient.chat().completions().create(params);

        String rawJson = completion.choices().get(0).message().content()
                .orElseThrow(() -> new RuntimeException("LLM returned no content"));

        try {
            return objectMapper.readValue(rawJson, LlmSkillExtractionResult.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse LLM response as valid JSON: " + e.getMessage(), e);
        }
    }
}