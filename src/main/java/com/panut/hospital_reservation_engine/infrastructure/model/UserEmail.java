package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.bed.BedStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "user_emails")
@Getter
public class UserEmail {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_email_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID userEmailId;

    @NotBlank
    @Email
    @Length(min = 8, max = 255)
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @NotNull
    @Column(name = "verified", nullable = false)
    private Boolean verified;

    protected UserEmail() {

    }

    @Builder
    public UserEmail(String email) {
        this.email = email;
    }

    @PrePersist
    private void defaultValue() {
        this.verified = false;
    }

    public String changeEmail(final String email) {
        this.email = email;
        this.verified = false;

        return this.email;
    }

    public void verify() {
        this.verified = true;
    }
}
