package com.app.whatsappbot.model.dto;

import java.util.List;


public record EntryDTO
        (
                List<ChangeDTO> changes
        ) {
}
