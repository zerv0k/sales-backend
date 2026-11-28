package br.edu.unifio.sales_backend.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity

public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    @ManyToOne
    @JoinColumn(name = "payment_method_id")
    private Short paymentMethodId;

    private BigDecimal subtotal;

    private BigDecimal discount_amount;

    private BigDecimal total_amount;

    private LocalDateTime created_at;
}
