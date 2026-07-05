package com.app.whatsappbot.service.impl;

import com.app.whatsappbot.config.WhatsAppProperties;
import com.app.whatsappbot.model.dto.SendMessageRequestDTO;
import com.app.whatsappbot.model.dto.TextDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class WhatsAppClient {

    private final RestClient restClient;
    private final WhatsAppProperties properties;

    public WhatsAppClient(RestClient restClient,
                          WhatsAppProperties properties) {
        this.restClient = restClient;
        this.properties = properties;
    }

    public void sendText(String to, String text) {

        SendMessageRequestDTO request =
                new SendMessageRequestDTO(
                        "whatsapp",
                        to,
                        "text",
                        new TextDTO(text)
                );

        try {
            restClient.post()
                    .uri("https://graph.facebook.com/v25.0/{phoneNumberId}/messages",
                            properties.getPhoneNumberId())
                    .header("Authorization", "Bearer " + properties.getToken())
                    .body(request)
                    .retrieve()
                    .body(String.class);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
}