package br.edu.unifio.sales_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaleResponseDTO {
    private Long id;
    private Long paymentMethodId;
    private BigDecimal subTotal;
    private LocalDateTime createdAt;
}
