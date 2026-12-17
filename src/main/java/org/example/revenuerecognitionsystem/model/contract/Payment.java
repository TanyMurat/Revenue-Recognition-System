package org.example.revenuerecognitionsystem.model.contract;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payment")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Payment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "contract_id", nullable = false, updatable = false)
    private Contract contract;


    @Column(nullable = false, precision = 9, scale = 2, updatable = false)
    private BigDecimal amount;

    @Column(name = "payment_date", nullable = false, updatable = false)
    private LocalDate paymentDate;


    @Column(name = "returned_date")
    private LocalDate returnedDate;


    public Payment(Contract contract, BigDecimal amount, LocalDate paymentDate) {
        this.contract = contract;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }


}
