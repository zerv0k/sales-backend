package br.edu.unifio.sales_backend.entity;

import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class Produto {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    private String descricao;

    private Short estoque;

    private BigDecimal preco;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
