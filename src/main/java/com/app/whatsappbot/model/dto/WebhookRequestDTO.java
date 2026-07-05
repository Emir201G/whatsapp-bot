package com.app.whatsappbot.model.dto;

import java.util.List;

public record WebhookRequestDTO
        (
                List<EntryDTO> entry
        ) {
}
