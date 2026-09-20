package com.panut.hospital_reservation_engine.infrastructure.model.version;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class EntityVersion {


    public static Long getVersion(EntityWithVersion entityWithVersion) {
        Long version = entityWithVersion.getVersion();
        return version == null
                ? 0
                : version;
    }

    public static Long getNextVersion(EntityWithVersion entityWithVersion) {
        return getVersion(entityWithVersion) + 1;
    }
}
