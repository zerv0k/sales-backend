package br.edu.unifio.sales_backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleUpdateRequestDTO {

    private long paymentMethodId;

    @DecimalMin(value = "0.00")
    private BigDecimal subTotal;

    private LocalDateTime createdAt;

    @DecimalMin(value = "0.00")
    private BigDecimal value;

    private Long categoryId;
}
