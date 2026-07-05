package com.app.whatsappbot.controller;

import com.app.whatsappbot.model.dto.WebhookRequestDTO;
import com.app.whatsappbot.service.impl.WebhookHandlerServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WhatsAppController {

    private final WebhookHandlerServiceImpl webhookHandlerService;

    public WhatsAppController(WebhookHandlerServiceImpl webhookHandlerService) {
        this.webhookHandlerService = webhookHandlerService;
    }

    @GetMapping
    public ResponseEntity<String> verify(
            @RequestParam("hub.mode") String mode,
            @RequestParam("hub.verify_token") String token,
            @RequestParam("hub.challenge") String challenge
    ) {
        return ResponseEntity.ok(
                webhookHandlerService.verify(mode, token, challenge)
        );
    }

    @PostMapping
    public ResponseEntity<String> receive(@RequestBody WebhookRequestDTO dto) {

        webhookHandlerService.handle(dto);

        return ResponseEntity.ok("EVENT_RECEIVED");
    }
}
