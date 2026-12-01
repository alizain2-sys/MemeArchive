package com.MemeArchive.MemeArchive.service;

import com.MemeArchive.MemeArchive.model.Meme;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class GeminiChatService {

    private final MemeService memeService;
    private final HttpClient httpClient;

    @Value("${gemini.api.key:}")
    private String apiKey;

    @Value("${gemini.model:gemini-3.8-flash}")
    private String model;

    public GeminiChatService(MemeService memeService) {
        this.memeService = memeService;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(15))
                .build();
    }

    public Map<String, Object> askHistorian(String question, Long focusedMemeId) {
        List<Meme> allMemes = memeService.getAllMemes();
        Meme focusedMeme = null;

        if (focusedMemeId != null) {
            focusedMeme = allMemes.stream()
                    .filter(m -> m.getId().equals(focusedMemeId))
                    .findFirst()
                    .orElse(null);
        }

        if (focusedMeme == null) {
            String qLower = question.toLowerCase();
            focusedMeme = allMemes.stream()
                    .filter(m -> qLower.contains(m.getName().toLowerCase())
                            || qLower.contains(m.getCatalogId().toLowerCase()))
                    .findFirst()
                    .orElse(null);
        }

        String archiveContext = buildArchiveContext(allMemes, focusedMeme);
        String cleanKey = apiKey == null ? "" : apiKey.trim().replace("\"", "").replace("'", "");

        if (cleanKey.isBlank() || cleanKey.equals("YOUR_GEMINI_API_KEY")) {
            return buildSmartArchiveFallback(question, allMemes, focusedMeme);
        }

        try {
            String prompt = """
                    You are the AI Meme Historian at MemeArchive, a curated digital culture museum.
                    Answer the researcher's question concisely (2-4 sentences) in an authoritative, engaging archival tone.
                    Prioritize facts from the MemeArchive MySQL Repository Context below, and supplement with verified internet history when helpful.
                    Do not use markdown headers or bullet lists; respond in clean, readable prose.

                    === MEMEARCHIVE REPOSITORY CONTEXT ===
                    %s

                    === RESEARCHER QUESTION ===
                    %s
                    """.formatted(archiveContext, question);

            String requestJson = "{\"contents\":[{\"parts\":[{\"text\":\""
                    + escapeJson(prompt)
                    + "\"}]}]}";

            String modelName = (model == null || model.isBlank())
                    ? "gemini-3.8-flash"
                    : model.trim().replace("models/", "");

            String endpoint = "https://generativelanguage.googleapis.com/v1beta/models/"
                    + modelName + ":generateContent?key=" + cleanKey;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endpoint))
                    .header("Content-Type", "application/json")
                    .timeout(Duration.ofSeconds(30))
                    .POST(HttpRequest.BodyPublishers.ofString(requestJson))
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                String replyText = extractGeminiText(response.body()).trim();

                if (!replyText.isBlank()) {
                    Map<String, Object> result = new HashMap<>();
                    result.put("reply", replyText);
                    result.put("source", "gemini");
                    if (focusedMeme != null) {
                        result.put("citationMemeId", focusedMeme.getId());
                    }
                    return result;
                }
            }

            System.err.println("Gemini API HTTP " + response.statusCode() + ": " + response.body());
            return buildSmartArchiveFallback(question, allMemes, focusedMeme);
        } catch (Exception e) {
            e.printStackTrace();
            return buildSmartArchiveFallback(question, allMemes, focusedMeme);
        }
    }

    private String escapeJson(String raw) {
        if (raw == null) return "";
        return raw.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    private String extractGeminiText(String jsonResponse) {
        Pattern pattern = Pattern.compile("\"text\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
        Matcher matcher = pattern.matcher(jsonResponse);
        if (matcher.find()) {
            return unescapeJson(matcher.group(1));
        }
        return "";
    }

    private String unescapeJson(String escaped) {
        return escaped.replace("\\n", "\n")
                .replace("\\r", "\r")
                .replace("\\t", "\t")
                .replace("\\\"", "\"")
                .replace("\\\\", "\\");
    }

    private String buildArchiveContext(List<Meme> allMemes, Meme focusedMeme) {
        if (focusedMeme != null) {
            return formatMemeRecord(focusedMeme);
        }
        return allMemes.stream()
                .limit(35)
                .map(this::formatMemeRecord)
                .collect(Collectors.joining("\n---\n"));
    }

    private String formatMemeRecord(Meme m) {
        String cat = m.getCategory() != null ? m.getCategory().getName() : "Uncategorized";
        return String.format(
                "CatalogID: %s | Name: %s | Category: %s | Era: %s | First Documented: %d | Peak: %d | Origin: %s | Cultural Meaning: %s",
                m.getCatalogId(), m.getName(), cat, m.getEra(),
                m.getFirstDocumentedYear(), m.getPopularizationYear(),
                m.getOrigin(), m.getMeaning()
        );
    }

    private Map<String, Object> buildSmartArchiveFallback(String question, List<Meme> allMemes, Meme focusedMeme) {
        Map<String, Object> result = new HashMap<>();
        result.put("source", "archive-db");

        if (focusedMeme != null) {
            String meaning = focusedMeme.getMeaning();
            String lowerMeaning = meaning.isEmpty()
                    ? ""
                    : Character.toLowerCase(meaning.charAt(0)) + meaning.substring(1);

            result.put("reply", String.format(
                    "%s (%s) was first documented in %d and reached mainstream viral peak in %d. %s Culturally, %s",
                    focusedMeme.getName(), focusedMeme.getCatalogId(),
                    focusedMeme.getFirstDocumentedYear(), focusedMeme.getPopularizationYear(),
                    focusedMeme.getOrigin(), lowerMeaning
            ));
            result.put("citationMemeId", focusedMeme.getId());
            return result;
        }

        String qLower = question.toLowerCase();
        List<Meme> keywordMatches = allMemes.stream()
                .filter(m -> (m.getEra() != null && qLower.contains(m.getEra().toLowerCase().substring(0, Math.min(4, m.getEra().length()))))
                        || (m.getCategory() != null && qLower.contains(m.getCategory().getName().toLowerCase()))
                        || (m.getTags() != null && List.of(m.getTags().split(",")).stream()
                                .anyMatch(t -> !t.trim().isEmpty() && qLower.contains(t.trim().toLowerCase()))))
                .toList();

        if (!keywordMatches.isEmpty()) {
            String names = keywordMatches.stream().map(Meme::getName).collect(Collectors.joining(", "));
            result.put("reply", String.format(
                    "From the MemeArchive repository, matching cataloged specimens include: %s. Select any specimen from the sidebar or ask about one by name for full archival provenance.",
                    names
            ));
            result.put("citationMemeId", keywordMatches.get(0).getId());
            return result;
        }

        String catalogSample = allMemes.stream().limit(5).map(Meme::getName).collect(Collectors.joining(", "));
        result.put("reply", String.format(
                "The MemeArchive registry currently indexes %d verified specimens (including %s). Ask about any artifact by name or select a Focus Specimen on the left for full provenance.",
                allMemes.size(), catalogSample
        ));
        return result;
    }
}