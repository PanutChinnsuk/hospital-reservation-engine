package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.operationroom.OperationRoomStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "operating_rooms")
@Getter
@DynamicUpdate
public class OperatingRoom {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "operating_room_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID operatingRoomid;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @NotBlank
    @Length(max = 90)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OperationRoomStatusEnum operationRoomStatusEnum;


    protected OperatingRoom() {


    }

    @Builder
    public OperatingRoom(Branch branch,
                         String name,
                         OperationRoomStatusEnum operationRoomStatusEnum) {
        this.branch = branch;
        this.name = name;
        this.operationRoomStatusEnum = operationRoomStatusEnum;
    }

}
