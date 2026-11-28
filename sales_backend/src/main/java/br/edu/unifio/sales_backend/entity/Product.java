package br.edu.unifio.sales_backend.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class Product {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String description;

    private Short stock;

    private BigDecimal value;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
