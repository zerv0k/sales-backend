package br.edu.unifio.sales_backend.dto.response;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryListResponseDTO {
    private Integer total;
    private List<CategoryResponseDTO> items;
}
