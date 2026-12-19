package com.ccms.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final RestClient restClient = RestClient.create();

    @Value("${app.brevo.api-key:}")
    private String brevoApiKey;

    @Value("${app.mail.from-name}")
    private String fromName;

    @Value("${app.mail.from-address}")
    private String fromAddress;

    public void sendHtml(String to, String subject, String html) {
        sendHtml(List.of(to), subject, html);
    }

    public void sendHtml(List<String> to, String subject, String html) {
        try {
            List<Map<String, String>> recipients = to.stream()
                    .map(email -> Map.of("email", email))
                    .toList();

            Map<String, Object> payload = Map.of(
                    "sender", Map.of(
                            "name", fromName,
                            "email", fromAddress
                    ),
                    "to", recipients,
                    "subject", subject,
                    "htmlContent", html
            );

            String response = restClient.post()
                    .uri("https://api.brevo.com/v3/smtp/email")
                    .header("api-key", brevoApiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .body(String.class);

            log.info("Email accepted by Brevo for {}: {}. Response: {}",
                    to, subject, response);

        } catch (RestClientResponseException e) {
            log.error("Brevo API error. Status: {}, Response: {}",
                    e.getStatusCode(), e.getResponseBodyAsString());
        } catch (RuntimeException e) {
            log.error("Failed to send email through Brevo to {}: {}",
                    to, e.getMessage(), e);
        }
    }
}
