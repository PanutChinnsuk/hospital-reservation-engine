package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.bed.BedStatusEnum;
import com.panut.hospital_reservation_engine.core.model.statuslist.invoice.InvoiceStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "beds")
@Getter
public class Bed {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "bed_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID bedId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @NotBlank
    @Length(max = 40)
    @Column(name = "bed_number", nullable = false)
    private String bedNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private BedStatusEnum bedStatusEnum;

    protected Bed() {

    }

    @Builder
    public Bed(Room room,
               String bedNumber,
               BedStatusEnum bedStatusEnum) {
        this.room = room;
        this.bedNumber = bedNumber;
        this.bedStatusEnum = bedStatusEnum;
    }
}
