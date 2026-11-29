package br.edu.unifio.sales_backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleCreateRequestDTO {

    @NotNull
    private Long paymentMethodId;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal subTotal;

    private LocalDateTime createdAt;

}