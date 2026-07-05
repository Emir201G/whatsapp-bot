package com.app.whatsappbot.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


public record ErrorResponse(
        String message,
        int status,
        String timestamp,
        String path) {
}
