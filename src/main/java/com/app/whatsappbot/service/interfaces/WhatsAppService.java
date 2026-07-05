package com.app.whatsappbot.service.interfaces;

import com.app.whatsappbot.model.dto.MessageDTO;

public interface WhatsAppService {
    String verifyToken(String mode, String token, String challenge);

    void processIncomingMessage(MessageDTO message);

    void sendMessage(String to, String text);
}
