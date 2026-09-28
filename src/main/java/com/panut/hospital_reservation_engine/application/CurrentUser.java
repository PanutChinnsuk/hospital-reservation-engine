package com.panut.hospital_reservation_engine.application;

import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.security.userdetails.UserDetailsPrincipal;
import jakarta.annotation.Nullable;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.UUID;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CurrentUser {

    private static boolean notAuthenticated(Authentication authentication) {
        return authentication == null
                || !authentication.isAuthenticated()
                || authentication.getPrincipal() == null
                || !UserDetailsPrincipal.class.isInstance(
                authentication.getPrincipal());
    }

    public static UserDetailsPrincipal getCurrentUser() {
        SecurityContext holder = SecurityContextHolder.getContext();

        Authentication authentication = holder.getAuthentication();

        if (notAuthenticated(authentication)) {
            throw new Unauthorized("Unauthorized current user.");
        }

        return (UserDetailsPrincipal) authentication.getPrincipal();
    }

    public static boolean isNotAuthenticated() {
        SecurityContext holder = SecurityContextHolder.getContext();
        Authentication authentication = holder.getAuthentication();

        return notAuthenticated(authentication);
    }

    public static UUID getCurrentUserId(@Nullable UUID userId) {
        return userId == null
                ? getCurrentUser().getUserId()
                : userId;
    }


    public static UUID getCurrentUserIdNullable() {
        if (isNotAuthenticated()) return null;

        return getCurrentUserId(null);
    }


}
