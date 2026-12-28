package org.example.revenuerecognitionsystem.model.contract;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.revenuerecognitionsystem.model.Product.Discount;
import org.example.revenuerecognitionsystem.model.Product.SoftwareProduct;
import org.example.revenuerecognitionsystem.model.customer.Customer;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "contract")
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false, updatable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "software_product_id", nullable = false, updatable = false)
    private SoftwareProduct softwareProduct;


    @Column(name = "software_version", nullable = false, length = 20, updatable = false)
    private String softwareVersion;

    @Column(name = "start_date", nullable = false, updatable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false, updatable = false)
    private LocalDate endDate;

    @Column(name = "additional_support_years", nullable = false, updatable = false)
    private int additionalSupportYears;

    @Column(name = "total_price", nullable = false, precision = 9, scale = 2, updatable = false)
    private BigDecimal totalPrice;

    @Column(name = "signed_date")
    private LocalDate signedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "discount_id", updatable = false)
    private Discount discount;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL)
    private List<Payment> payments = new ArrayList<>();

    public Contract(Customer customer, SoftwareProduct softwareProduct, LocalDate startDate,
                    LocalDate endDate, int additionalSupportYears, BigDecimal totalPrice,
                    Discount discount) {
        this.customer = customer;
        this.softwareProduct = softwareProduct;
        this.softwareVersion = softwareProduct.getCurrentVersion(); // copied, not linked
        this.startDate = startDate;
        this.endDate = endDate;
        this.additionalSupportYears = additionalSupportYears;
        this.totalPrice = totalPrice;
        this.discount = discount;
    }

    public boolean isSigned() {
        return signedDate != null;
    }





}
