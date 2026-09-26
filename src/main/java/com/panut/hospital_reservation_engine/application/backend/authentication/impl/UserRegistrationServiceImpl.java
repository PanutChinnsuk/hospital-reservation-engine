package com.panut.hospital_reservation_engine.application.backend.authentication.impl;

import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.authentication.service.UserRegistrationService;
import com.panut.hospital_reservation_engine.application.backend.authentication.service.sessiontokens.AuthenticationSessionService;
import com.panut.hospital_reservation_engine.application.backend.users.role.service.UserRoleService;
import com.panut.hospital_reservation_engine.application.backend.users.user.email.service.UserEmailCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.user.service.UserCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.user.validator.UserRegistrationValidator;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserRegistrationServiceImpl implements UserRegistrationService {
    private final UserEmailCreateService userEmailCreateService;
    private final UserCreateService userCreateService;
    private final UserRegistrationValidator userRegistrationValidator;
    private final AuthenticationSessionService authenticationSessionService;
    private final UserRoleService userRoleService;

    public UserRegistrationServiceImpl(UserEmailCreateService userEmailCreateService,
                                       UserCreateService userCreateService,
                                       UserRegistrationValidator userRegistrationValidator,
                                       AuthenticationSessionService authenticationSessionService,
                                       UserRoleService userRoleService) {
        this.userEmailCreateService = userEmailCreateService;
        this.userCreateService = userCreateService;
        this.userRegistrationValidator = userRegistrationValidator;
        this.authenticationSessionService = authenticationSessionService;
        this.userRoleService = userRoleService;
    }

    @Override
    public Map<String, String> register(final UserRegistrationData data,
                                        final String clientAddress) {
        userRegistrationValidator.validateUsernameAndEmail(data);
        UserEmail userEmail = userEmailCreateService.createUserEmail(
                data.getEmail());
        User user = userCreateService.createUser(data, userEmail);
        userRoleService.addDefaultRole(user);

        return authenticationSessionService.getAuthenticationTokens(user, clientAddress);
    }


}

