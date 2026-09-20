package com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel;


import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;

import java.time.LocalDateTime;
import java.util.UUID;

public interface AuthenticationSession {
    UserSession getSession();
    UserModel getUser();
    LocalDateTime getExpiresAt();
    Boolean getRevoked();
    LocalDateTime getCreatedAt();
    String getClientAddress();
    UUID getSessionId();

    void revoke();
}
