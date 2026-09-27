package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "users")
@Getter
@DynamicUpdate
@DynamicInsert
public class User implements UserModel {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id", columnDefinition = "BINARY(16)", updatable = false)
    private UUID userId;

    @NotBlank
    @Column(name = "username", nullable = false, unique = true)
    @Length(min = 3, max = 40)
    private String username;

    @NotBlank
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @NotBlank
    @Column(name = "recovery_password_hash", nullable = false)
    private String recoveryPasswordHash;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_email_id", nullable = false, unique = true)
    private UserEmail userEmail;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private UserStatusEnum userStatusEnum;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private Set<UserRole> userRoles;

    @Override
    public List<SimpleGrantedAuthority> getSimpleGrantedAuthorities() {
        return userRoles.stream().map(r -> new SimpleGrantedAuthority(
                "ROLE_" + r.getUserRoleType().getUserRoleEnum().toString()
        )).toList();
    }

    public List<String> getRoleStringList() {
        return userRoles.stream()
                .map(r -> r.getUserRoleType().getUserRoleEnum().toString()
        ).toList();
    }

    public CachedUser toCachedUser() {
        return new CachedUser(userId, userStatusEnum, getRoleStringList());
    }


    protected User() {

    }

    @Builder
    public User(String username,
                String passwordHash,
                String recoveryPasswordHash,
                UserEmail userEmail) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.recoveryPasswordHash = recoveryPasswordHash;
        this.userEmail = userEmail;

    }


    @PrePersist
    private void defaultValue() {
        this.userStatusEnum = UserStatusEnum.ACTIVE;
    }



    public void toTestUser(UUID randomUUID) {
        if (this.userId != null || this.userRoles != null ||
        this.version != null) {
            throw new IllegalStateException("Cannot use commited user from db in testing" +
                    " session.");
        }


        this.userId = randomUUID;
        this.userRoles = Collections.emptySet();
        this.version = 0L;
    }


    public boolean isEmailVerified() {
        UserEmail thisUserEmail = this.userEmail;
        String email = thisUserEmail.getEmail();

        if (email == null || email.isBlank()) return false;

        return thisUserEmail.getVerified();
    }


    public void changePassword(String newPasswordHash) {
        this.passwordHash = newPasswordHash;
    }

    public void changeRecoveryPassword(String newRecoveryPasswordHash) {
        this.recoveryPasswordHash = newRecoveryPasswordHash;
    }

}
