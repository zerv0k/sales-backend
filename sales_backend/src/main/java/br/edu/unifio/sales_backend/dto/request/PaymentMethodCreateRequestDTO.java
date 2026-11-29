package br.edu.unifio.sales_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentMethodCreateRequestDTO {

    @NotBlank
    private String name;

    private String description;

    private Boolean isActive = true;

}