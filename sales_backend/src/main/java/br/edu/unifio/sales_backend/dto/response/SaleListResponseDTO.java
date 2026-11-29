package br.edu.unifio.sales_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SaleListResponseDTO {
    private int total;
    private List<SaleResponseDTO>items;
}
