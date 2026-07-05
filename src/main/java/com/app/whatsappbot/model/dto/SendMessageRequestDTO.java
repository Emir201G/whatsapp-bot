package com.app.whatsappbot.model.dto;


public record SendMessageRequestDTO
        (
                String messaging_product,
                String to,
                String type,
                TextDTO text
        ) {

}
