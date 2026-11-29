package br.edu.unifio.sales_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentMethodResponseDTO {
    private Long id;
    private String name;
    private String description;
}
