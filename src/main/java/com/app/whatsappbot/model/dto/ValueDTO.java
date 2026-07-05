package com.app.whatsappbot.model.dto;

import java.util.List;


public record ValueDTO
        (
                String messaging_product,
                List<ContactDTO> contacts,
                List<MessageDTO> messages
        ) {
}
