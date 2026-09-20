package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.room.RoomTypeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "rooms")
@Getter
@DynamicInsert
public class Room {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "room_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID roomId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @NotBlank
    @Length(max = 45)
    @Column(name = "room_number", nullable = false, unique = true)
    private String roomNumber;


    @NotBlank
    @Enumerated(EnumType.STRING)
    @Column(name = "room_type", nullable = false)
    private RoomTypeEnum roomTypeEnum;

    @Positive
    @NotNull
    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    protected Room() {

    }

    @Builder
    public Room(Branch branch,
                String roomNumber,
                RoomTypeEnum roomTypeEnum,
                Integer capacity) {
        this.branch = branch;
        this.roomNumber = roomNumber;
        this.roomTypeEnum = roomTypeEnum;
        this.capacity = capacity;
    }
}
