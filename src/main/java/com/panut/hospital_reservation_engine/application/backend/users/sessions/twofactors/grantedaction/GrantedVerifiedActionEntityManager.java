package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction;

import com.panut.hospital_reservation_engine.infrastructure.model.GrantedVerifiedAction;
import com.panut.hospital_reservation_engine.infrastructure.repository.GrantedVerifiedActionRepository;
import org.springframework.stereotype.Component;

@Component
public class GrantedVerifiedActionEntityManager {
    private final GrantedVerifiedActionRepository grantedVerifiedActionRepository;

    public GrantedVerifiedActionEntityManager(GrantedVerifiedActionRepository grantedVerifiedActionRepository) {
        this.grantedVerifiedActionRepository = grantedVerifiedActionRepository;
    }

    public GrantedVerifiedAction save(final GrantedVerifiedAction grantedVerifiedAction) {
        return grantedVerifiedActionRepository.save(grantedVerifiedAction);
    }
}
