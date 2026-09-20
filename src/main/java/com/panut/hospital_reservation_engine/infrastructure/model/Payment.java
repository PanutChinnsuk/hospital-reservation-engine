package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.payment.PaymentMethodEnum;
import com.panut.hospital_reservation_engine.core.model.statuslist.invoice.InvoiceStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payments")
@Getter
@DynamicInsert
@Immutable
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "payment_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID paymentId;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "invoice_id", nullable = false, updatable = false, unique = true)
    private Invoice invoice;

    @NotNull
    @PositiveOrZero
    @Column(name = "amount", nullable = false, updatable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false, updatable = false)
    private PaymentMethodEnum paymentMethodEnum;

    @CreationTimestamp
    @Column(name = "paid_at", nullable = false, updatable = false)
    private LocalDateTime paidAt;


    protected Payment() {

    }

    @Builder
    public Payment(Invoice invoice,
                   BigDecimal amount,
                   PaymentMethodEnum paymentMethodEnum) {
        this.invoice = invoice;
        this.amount = amount;
        this.paymentMethodEnum = paymentMethodEnum;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }
}
