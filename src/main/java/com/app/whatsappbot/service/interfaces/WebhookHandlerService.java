package com.app.whatsappbot.service.interfaces;

import com.app.whatsappbot.model.dto.WebhookRequestDTO;

public interface WebhookHandlerService {
    String verify(String mode, String token, String challenge);
    void handle(WebhookRequestDTO dto);
}
