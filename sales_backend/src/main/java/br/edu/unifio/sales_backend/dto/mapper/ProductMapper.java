package br.edu.unifio.sales_backend.dto.mapper;

import java.util.List;
import org.springframework.stereotype.Component;

import br.edu.unifio.sales_backend.dto.request.ProductCreateRequestDTO;
import br.edu.unifio.sales_backend.dto.request.ProductUpdateRequestDTO;
import br.edu.unifio.sales_backend.dto.response.ProductListResponseDTO;
import br.edu.unifio.sales_backend.dto.response.ProductResponseDTO;
import br.edu.unifio.sales_backend.entity.Product;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductMapper {

    private final CategoryMapper categoryMapper;

    public Product toEntity(ProductCreateRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.set_active(dto.getIsActive() != null ? dto.getIsActive() : true);
        product.setValue(dto.getValue());
        return product;
    }

    public void updateEntityFromDTO(ProductUpdateRequestDTO dto, Product product) {
        if (dto == null || product == null) {
            return;
        }
        if (dto.getName() != null && !dto.getName().isBlank()) {
            product.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            product.setDescription(dto.getDescription());
        }
        if (dto.getIsActive() != null) {
            product.set_active(dto.getIsActive());
        }
        if (dto.getValue() != null) {
            product.setValue(dto.getValue());
        }
    }

    public ProductResponseDTO toResponseDTO(Product product) {
        if (product == null) {
            return null;
        }
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setActive(product.is_active());
        dto.setValue(product.getValue());
        dto.setCategory(categoryMapper.toResponseDTO(product.getCategory()));
        return dto;
    }

    public ProductListResponseDTO toListResponseDTO(List<Product> products) {
        List<ProductResponseDTO> items = products.stream()
                .map(this::toResponseDTO)
                .toList();

        return new ProductListResponseDTO(items.size(), items);
    }
}
