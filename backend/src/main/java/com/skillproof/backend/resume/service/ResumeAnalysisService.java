package com.skillproof.backend.resume.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.skillproof.backend.resume.dto.LlmResumeExtractionResult;
import org.springframework.stereotype.Service;

@Service
public class ResumeAnalysisService {

    private final OpenAIClient openAIClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ResumeAnalysisService(OpenAIClient openAIClient) {
        this.openAIClient = openAIClient;
    }

    public LlmResumeExtractionResult analyzeResume(String resumeText) {
        String systemPrompt = """
                You are a technical recruiter assistant. Read the resume text below and extract
                every technical skill the candidate claims (programming languages, frameworks,
                tools, databases, concepts). Do not extract soft skills or generic phrases.

                For each skill, provide:
                - skillName: the specific skill (e.g. "Spring Boot", not "backend development")
                - category: a short grouping like "Language", "Framework", "Database", "Tool", "Concept"
                - context: a short quote or paraphrase of the surrounding text showing where this
                  skill was mentioned (e.g. a project line or the skills section entry)

                Also extract the candidate's name if it appears at the top of the resume.

                Respond with ONLY valid JSON matching this exact shape, no other text:
                {
                  "candidateName": "string or null",
                  "skills": [
                    {
                      "skillName": "string",
                      "category": "string",
                      "context": "string"
                    }
                  ]
                }
                """;

        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
                .model("gemini-flash-latest")
                .addSystemMessage(systemPrompt)
                .addUserMessage(resumeText)
                .build();

        ChatCompletion completion = openAIClient.chat().completions().create(params);

        String rawJson = completion.choices().get(0).message().content()
                .orElseThrow(() -> new RuntimeException("LLM returned no content"));

        try {
            return objectMapper.readValue(rawJson, LlmResumeExtractionResult.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse LLM response as valid JSON: " + e.getMessage(), e);
        }
    }
}