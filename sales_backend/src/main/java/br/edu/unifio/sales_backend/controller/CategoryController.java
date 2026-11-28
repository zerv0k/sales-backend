package br.edu.unifio.sales_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unifio.sales_backend.dto.mapper.CategoryMapper;
import br.edu.unifio.sales_backend.dto.request.CategoryCreateRequestDTO;
import br.edu.unifio.sales_backend.dto.request.CategoryUpdateRequestDTO;
import br.edu.unifio.sales_backend.dto.response.CategoryListResponseDTO;
import br.edu.unifio.sales_backend.dto.response.CategoryResponseDTO;
import br.edu.unifio.sales_backend.entity.Category;
import br.edu.unifio.sales_backend.service.CategoryService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;


@RestController 
@RequestMapping("/category")
public class CategoryController {

    private final CategoryMapper categoryMapper;
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService, CategoryMapper categoryMapepr) {
        this.categoryService = categoryService;
        this.categoryMapper = categoryMapepr;
    }

    @GetMapping
    public CategoryListResponseDTO list() {
        List<Category> rawCategories = categoryService.findAll();
        return categoryMapper.toListResponseDTO(rawCategories);
    }

    @GetMapping("/{id}")
    public CategoryResponseDTO retrieve(@PathVariable Long id) {
        Category category = categoryService.findById(id);
        return categoryMapper.toResponseDTO(category);
    }

    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponseDTO create(@Valid @RequestBody CategoryCreateRequestDTO categoryCreateRequestDTO) {
        Category category = categoryMapper.toEntity(categoryCreateRequestDTO);
        Category savedCategory = categoryService.create(category);
        return categoryMapper.toResponseDTO(savedCategory);
    }

    @PatchMapping("/{id}")
    public CategoryResponseDTO partialUpdate(@PathVariable Long id, 
                                            @Valid @RequestBody CategoryUpdateRequestDTO categoryUpdateRequestDTO) {
        Category existingCategory = categoryService.findById(id);
        categoryMapper.updateEntityFromDTO(categoryUpdateRequestDTO, existingCategory);
        
        Category updatedCategory = categoryService.update(existingCategory);
        return categoryMapper.toResponseDTO(updatedCategory);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        categoryService.delete(id);
    }
}
