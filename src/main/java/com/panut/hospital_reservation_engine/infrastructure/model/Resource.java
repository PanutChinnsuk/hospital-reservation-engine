package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.resource.ResourceTypeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "resources")
@Getter
public class Resource {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "resource_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID resourceId;

    @NotBlank
    @Length(max = 125)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @NotBlank
    @Enumerated(EnumType.STRING)
    @Column(name = "resource_type", nullable = false)
    private ResourceTypeEnum resourceTypeEnum;


    @PositiveOrZero
    @NotNull
    @Column(name = "quantity", nullable = false)
    private Integer quantity;


    protected Resource() {

    }


    @Builder
    public Resource(String name,
                    ResourceTypeEnum resourceTypeEnum,
                    Integer quantity) {
        this.name = name;
        this.resourceTypeEnum = resourceTypeEnum;
        this.quantity = quantity;
    }
}
