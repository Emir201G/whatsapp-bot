package com.app.whatsappbot.model.dto;


public record InteractiveDTO
        (
                String type,
                ButtonReplyDTO button_replay,
                ListReplayDTO list_replay
        ) {

}
