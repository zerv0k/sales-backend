package br.edu.unifio.sales_backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleProductListResponseDTO {

    private int total;
    private List<SaleProductResponseDTO> items;
}
