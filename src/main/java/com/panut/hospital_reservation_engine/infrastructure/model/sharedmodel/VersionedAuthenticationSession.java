package com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel;

import com.panut.hospital_reservation_engine.infrastructure.model.version.EntityWithVersion;

public interface VersionedAuthenticationSession extends AuthenticationSession, EntityWithVersion {
}
