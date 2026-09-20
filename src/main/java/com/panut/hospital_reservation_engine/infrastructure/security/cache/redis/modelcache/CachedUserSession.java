package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.VersionedAuthenticationSession;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CachedUserSession implements VersionedAuthenticationSession {
    private Long version;
    private UUID sessionId;
    private CachedUser user;
    private LocalDateTime expiresAt;
    private Boolean revoked;
    private String clientAddress;





    @JsonIgnore
    @Override
    public UserSession getSession() {
        return null;
    }


    @JsonIgnore
    @Override
    public LocalDateTime getCreatedAt() {
        return null;
    }


    @JsonIgnore
    @Override
    public UUID getSessionId() {
        return this.sessionId;
    }


    @JsonIgnore
    @Override
    public void revoke() {
        this.revoked = true;
    }



}
