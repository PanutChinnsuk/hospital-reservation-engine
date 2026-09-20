package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.appointment.AppointmentTypeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Entity
@Table(name = "appointment_types", uniqueConstraints =
       @UniqueConstraint(columnNames = {"name", "duration_minutes"})

)
@Getter
public class AppointmentType {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "appointment_type_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID appointmentTypeId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "name", nullable = false, updatable = false)
    private AppointmentTypeEnum appointmentTypeEnum;

    @NotNull
    @Positive
    @Column(name = "duration_minutes", nullable = false, updatable = false)
    private Integer durationMinute;

    protected AppointmentType() {

    }

    @Builder
    public AppointmentType(AppointmentTypeEnum appointmentTypeEnum,
                           Integer durationMinute) {
        this.appointmentTypeEnum = appointmentTypeEnum;
        this.durationMinute = durationMinute;
    }


}
