package com.app.whatsappbot.model.entity;

import com.app.whatsappbot.enums.ConversationState;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class UserSession {
    @Id
    private String phoneNumber;
    @Enumerated(EnumType.STRING)
    private ConversationState state;
}
