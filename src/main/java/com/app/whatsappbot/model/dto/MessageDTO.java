package com.app.whatsappbot.model.dto;


public record MessageDTO
        (
                String from,
                String id,
                String type,
                TextDTO text,
                InteractiveDTO interactive
        ) {
}
