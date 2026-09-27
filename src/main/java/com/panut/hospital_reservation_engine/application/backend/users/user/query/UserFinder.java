package com.panut.hospital_reservation_engine.application.backend.users.user.query;

import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserFinder {
    private final UserRepository userRepository;

    public UserFinder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findByUsernameForAuthentication(final String username) {
        return userRepository.findByUsernameForAuthentication(username)
                .orElseThrow(() -> new NotFound("User not found by username."));
    }


    public User getForAuthority(final UUID userId) {
        return userRepository.findByIdForAuthority(userId)
                .orElseThrow(() -> new NotFound("User not found by id for authority."));
    }


    public User findForTwoFactor(final UUID userId) {
        return userRepository.findByIdForTwoFactor(userId)
                .orElseThrow(() -> new NotFound("User not found by id for two factor request."));
    }

    public User findGenericUser(final UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFound("User not found by id for generic purpose."));
    }

    public User findGenericUser(final String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFound("User not found by username for generic purpose."));
    }




}
