package br.edu.unifio.sales_backend.dto.mapper;

import java.util.List;
import org.springframework.stereotype.Component;

import br.edu.unifio.sales_backend.dto.request.CategoryCreateRequestDTO;
import br.edu.unifio.sales_backend.dto.request.CategoryUpdateRequestDTO;
import br.edu.unifio.sales_backend.dto.response.CategoryListResponseDTO;
import br.edu.unifio.sales_backend.dto.response.CategoryResponseDTO;
import br.edu.unifio.sales_backend.entity.Category;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryCreateRequestDTO dto) {
        if (dto == null) {
            return null;
        }
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return category;
    }

    public void updateEntityFromDTO(CategoryUpdateRequestDTO dto, Category category) {
        if (dto == null || category == null) {
            return;
        }
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
    }

    public CategoryResponseDTO toResponseDTO(Category category) {
        if (category == null) {
            return null;
        }
        return new CategoryResponseDTO(
            category.getId(),
            category.getName(),
            category.getDescription()
        );
    }

    public List<CategoryResponseDTO> toResponseDTOList(List<Category> categories) {
        return categories.stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public CategoryListResponseDTO toListResponseDTO(List<Category> categories) {
        List<CategoryResponseDTO> items = categories.stream()
                .map(this::toResponseDTO)
                .toList();

        return new CategoryListResponseDTO(items.size(), items);
    }
}
