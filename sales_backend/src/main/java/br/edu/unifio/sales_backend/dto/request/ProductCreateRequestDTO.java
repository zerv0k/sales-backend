package br.edu.unifio.sales_backend.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCreateRequestDTO {

    @NotBlank
    private String name;

    private String description;

    private Boolean isActive = true;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal value;

    @NotNull
    private Long categoryId;
}
