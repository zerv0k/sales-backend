package br.edu.unifio.sales_backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity

public class SaleProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    private Short saleId;

    private Short product_id;

    private BigDecimal quantity;

    private BigDecimal unity_price;

    private BigDecimal total_amount;
}
