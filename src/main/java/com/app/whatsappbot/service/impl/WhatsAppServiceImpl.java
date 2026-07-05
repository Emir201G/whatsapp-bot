package com.app.whatsappbot.service.impl;

import com.app.whatsappbot.config.WhatsAppProperties;
import com.app.whatsappbot.model.dto.MessageDTO;
import com.app.whatsappbot.service.interfaces.WhatsAppService;
import org.springframework.stereotype.Service;


@Service
public class WhatsAppServiceImpl implements WhatsAppService {
    private final WhatsAppClient whatsAppClient;
    private final WhatsAppProperties properties;

    public WhatsAppServiceImpl(WhatsAppClient whatsAppClient,
                               WhatsAppProperties properties) {
        this.whatsAppClient = whatsAppClient;
        this.properties = properties;
    }


    @Override
    public String verifyToken(String mode, String token, String challenge) {

        if ("subscribe".equalsIgnoreCase(mode)
                && token != null
                && token.equals(properties.getVerifyToken())) {
            return challenge;
        }

        throw new RuntimeException("Invalid verify token");
    }




    @Override
    public void processIncomingMessage(MessageDTO message) {

        if (message == null || message.getType() == null) return;

        String from = message.getFrom();

        if ("text".equalsIgnoreCase(message.getType())) {
            sendWelcomeMenu(from);
        }
    }


    @Override
    public void sendMessage(String to, String text) {
        whatsAppClient.sendText(to, text);
    }

    private void sendWelcomeMenu(String to) {

        String menu = """
                👋 Bienvenido
                
                1️⃣ Turnos
                2️⃣ Horarios
                3️⃣ Ubicación
                4️⃣ Asesor
                
                Responde con un número.
                """;

        sendMessage(to, menu);
    }
}
