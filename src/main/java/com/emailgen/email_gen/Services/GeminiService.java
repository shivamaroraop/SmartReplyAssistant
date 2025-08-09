package com.emailgen.email_gen.Services;

import com.emailgen.email_gen.DTOs.Request.Content;
import com.emailgen.email_gen.DTOs.Request.GeminiReq;
import com.emailgen.email_gen.DTOs.Request.Part;
import com.emailgen.email_gen.DTOs.Response.Candidates;
import com.emailgen.email_gen.DTOs.Response.GeminiResp;
import com.emailgen.email_gen.Entity.EmailRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class GeminiService {

    private final WebClient webClient;
    private final String apiKey;
    public GeminiService(@Value("${gemini.api.key}") String apiKey) {
        this.apiKey = apiKey;
        this.webClient = WebClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com/v1beta/models")
                .build();
    }

    public Mono<String> generateEmail(EmailRequest emailRequest) {
        String prompt=buildprompt(emailRequest);
        GeminiReq req=createreq(prompt);
        return webClient.post()
                .uri("/gemini-2.0-flash:generateContent")
                .header("X-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(req)
                .retrieve()
                .bodyToMono(GeminiResp.class)
                .map(this::extractTextFromDto)
                .onErrorReturn("Error occured while generating text");
    }
    private GeminiReq createreq(String prompt) {
        Part part = new Part(prompt);
        Content content = new Content(List.of(part));
        return new GeminiReq(List.of(content));
    }
    private String extractTextFromDto(GeminiResp resp) {
        if(resp.getCandidates()!=null&& !resp.getCandidates().isEmpty()){
            Candidates candidate = resp.getCandidates().get(0);
            if(candidate.getContent()!=null && !candidate.getContent().getParts().isEmpty()){
                return candidate.getContent().getParts().get(0).getText();
            }
        }
        return "No Response Generated";
    }
    String buildprompt(EmailRequest emailRequest) {
        StringBuilder prompt=new StringBuilder();
            prompt.append("Generate a ");
          if(emailRequest.getTone()!=null && !emailRequest.getTone().isEmpty())prompt.append(emailRequest.getTone());
          else prompt.append("Professional");
           prompt.append(" email reply ").append("for the mail :- ").append(emailRequest.getEmailcontent()).append("\n");
           prompt.append("Please don't generate a subject line ");
           return prompt.toString();
    }
}
