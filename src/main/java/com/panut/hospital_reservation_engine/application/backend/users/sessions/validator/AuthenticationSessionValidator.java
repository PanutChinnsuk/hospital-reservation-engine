package com.panut.hospital_reservation_engine.application.backend.users.sessions.validator;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.user.validator.UserValidator;
import com.panut.hospital_reservation_engine.application.http.CurrentHttpServletRequest;
import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.VersionedAuthenticationSession;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import com.panut.hospital_reservation_engine.infrastructure.model.version.EntityVersion;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Component
@Slf4j
public class AuthenticationSessionValidator {
    private final UserValidator userValidator;
    private final UserSessionProperty userSessionProperty;

    public AuthenticationSessionValidator(UserValidator userValidator,
                                          UserSessionProperty userSessionProperty) {
        this.userValidator = userValidator;
        this.userSessionProperty = userSessionProperty;
    }

    private final boolean BLACKLIST_JWT_ON_UNAUTHORIZED = true;


    @OverloadHelper
    private void validate(final VersionedAuthenticationSession session,
                        final @Nullable UUID userIdForValidation,
                        final @Nullable Long version,
                          final @Nullable String clientAddress,
                          final @Nullable String jwtIndividualKey) {
        log.info("Validate user session.");

        UUID currentUserId = userIdForValidation == null
                ? CurrentUser.getCurrentUser().getUserId()
                : userIdForValidation;


        String currentClientAddress = clientAddress == null
                ? ServletRequestClientAddress.getRaw(
                CurrentHttpServletRequest.getCurrentRequest())
                : clientAddress;


        UserModel originalUser = session.getUser();
        userValidator.validateUserStatus(originalUser);

        LocalDateTime now = LocalDateTime.now();
        boolean versionExist = version != null;




        boolean sameUser = currentUserId.equals(originalUser.getUserId());
        boolean revoked = session.getRevoked();
        boolean expired = session.getExpiresAt().isBefore(now) || session
                .getExpiresAt().equals(now);
        boolean sameAddress = session.getClientAddress().equals(currentClientAddress);
        boolean sameVersion = versionExist && EntityVersion.getVersion(session)
                .equals(version);



        if (!sameUser || revoked || expired || !sameAddress ||
                (versionExist && !sameVersion)) {


            throw new Unauthorized("Unauthorized session.",
                    BLACKLIST_JWT_ON_UNAUTHORIZED, jwtIndividualKey);
        }


        if (session instanceof UserRefreshToken urt) {
            log.info("Validate session from refresh session.");
            validateSessionCanRefresh(urt);
            validateAuthenticationSession(urt.getSession(), clientAddress);
        }

    }



    public void validateSessionCanRefresh(UserRefreshToken userRefreshToken) {

        LocalDateTime threshold = userRefreshToken.getSession()
                .getExpiresAt().minus(userSessionProperty.getRefreshThresholdMinutes(),
                        ChronoUnit.MINUTES);
        boolean canRefresh = LocalDateTime.now().isAfter(threshold);



        if (!canRefresh) {
            throw new BusinessException("User session can't be refresh at this time.");
        }
    }

    //CASE OF >= 2 PEOPLE LOGGED INTO SAME USER BUT "ACCIDENTALLY" HAVE SWITCHED
    //THEIR REFRESH TOKEN
    public void validateMatchedUserSessionIdentifier(final UUID matchedUserSessionId,
                                           final UserRefreshToken userRefreshToken) {
        UserSession fromRefresh = userRefreshToken.getSession();

        boolean sameSession = matchedUserSessionId.equals(fromRefresh.getSessionId());

        if (!sameSession) {
            throw new Unauthorized("Mismatched identified user session.");
        }
    }


    public void validateAuthenticationSession(final VersionedAuthenticationSession session) {
        validate(session, null, null, null
                , null);

    }

    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final String clientAddress) {
        validate(session, null, null, clientAddress,
                null);

    }


    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final long version) {
        validate(session, null, version, null,
                null);

    }

    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final long version,
                                              final String clientAddress) {
        validate(session, null, version, clientAddress,
                null);

    }

    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final UUID userIdForValidation,
                                              final long version,
                                              final String clientAddress) {
        validate(session, userIdForValidation, version, clientAddress,
                null);

    }



    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final UserModel userForValidation) {
        validate(session, userForValidation.getUserId(), null,
                null,
                null);

    }

    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final UserModel userForValidation,
                                              final String clientAddress) {
        validate(session, userForValidation.getUserId(), null,
                clientAddress,
                null);

    }

    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final UserModel userForValidation,
                                              final long version) {
        validate(session, userForValidation.getUserId(), version, null,
                null);

    }

    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final UserModel userForValidation,
                                              final long version,
                                              String clientAddress) {
        validate(session, userForValidation.getUserId(), version,
                clientAddress,
                null);

    }

    public void validateAuthenticationSession(final VersionedAuthenticationSession session,
                                              final UserModel userForValidation,
                                              final long version,
                                              String clientAddress,
                                              String jwtIndividualKey) {
        validate(session, userForValidation.getUserId(), version,
                clientAddress,
                jwtIndividualKey);

    }


}
