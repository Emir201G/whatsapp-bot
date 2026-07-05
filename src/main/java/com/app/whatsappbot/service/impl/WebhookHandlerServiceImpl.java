package com.app.whatsappbot.service.impl;

import com.app.whatsappbot.model.dto.WebhookRequestDTO;
import com.app.whatsappbot.service.interfaces.WebhookHandlerService;
import com.app.whatsappbot.service.interfaces.WhatsAppService;
import org.springframework.stereotype.Service;

@Service
public class WebhookHandlerServiceImpl implements WebhookHandlerService {

    private final WhatsAppService whatsAppService;

    public WebhookHandlerServiceImpl(WhatsAppService whatsAppService) {
        this.whatsAppService = whatsAppService;
    }


    public String verify(String mode, String token, String challenge) {
        return whatsAppService.verifyToken(mode, token, challenge);
    }

    public void handle(WebhookRequestDTO dto) {

        if (dto == null || dto.entry() == null || dto.entry().isEmpty()) {
            return;
        }

        dto.entry().forEach(entry ->
                entry.changes().forEach(change -> {

                    var value = change.value();

                    if (value == null || value.messages() == null || value.messages().isEmpty()) {
                        return;
                    }
    
                    var message = value.messages().get(0);

                    whatsAppService.processIncomingMessage(message);
                })
        );
    }
}