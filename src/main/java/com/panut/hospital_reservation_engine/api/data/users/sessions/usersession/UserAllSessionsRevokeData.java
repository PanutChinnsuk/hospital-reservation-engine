package com.panut.hospital_reservation_engine.api.data.users.sessions.usersession;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class UserAllSessionsRevokeData {
    @NotNull
    private UUID userId;
}
