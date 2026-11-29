package br.edu.unifio.sales_backend.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleProductUpdateRequestDTO {

    private String name;

    private String description;

    private Boolean isActive;

    @DecimalMin(value = "0.00")
    private BigDecimal value;

    private Long categoryId;
}
