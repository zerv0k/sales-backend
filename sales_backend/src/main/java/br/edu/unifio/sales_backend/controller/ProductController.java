package br.edu.unifio.sales_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unifio.sales_backend.dto.mapper.ProductMapper;
import br.edu.unifio.sales_backend.dto.request.ProductCreateRequestDTO;
import br.edu.unifio.sales_backend.dto.request.ProductUpdateRequestDTO;
import br.edu.unifio.sales_backend.dto.response.ProductListResponseDTO;
import br.edu.unifio.sales_backend.dto.response.ProductResponseDTO;
import br.edu.unifio.sales_backend.entity.Product;
import br.edu.unifio.sales_backend.service.ProductService;
import jakarta.validation.Valid;

@RestController 
@RequestMapping("/products")
public class ProductController {

    private final ProductMapper productMapper;
    private final ProductService productService;

    public ProductController(ProductService productService, ProductMapper productMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
    }

    @GetMapping
    public ProductListResponseDTO list() {
        List<Product> rawProducts = productService.findAll();
        return productMapper.toListResponseDTO(rawProducts);
    }

    @GetMapping("/{id}")
    public ProductResponseDTO retrieve(@PathVariable Long id) {
        Product product = productService.findById(id);
        return productMapper.toResponseDTO(product);
    }

    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDTO create(@Valid @RequestBody ProductCreateRequestDTO productCreateRequestDTO) {
        Product product = productMapper.toEntity(productCreateRequestDTO);
        Product savedProduct = productService.create(product, productCreateRequestDTO.getCategoryId());
        return productMapper.toResponseDTO(savedProduct);
    }

    @PatchMapping("/{id}")
    public ProductResponseDTO partialUpdate(@PathVariable Long id, 
                                            @Valid @RequestBody ProductUpdateRequestDTO productUpdateRequestDTO) {
        Product existingProduct = productService.findById(id);
        productMapper.updateEntityFromDTO(productUpdateRequestDTO, existingProduct);
        
        Product updatedProduct = productService.update(existingProduct, productUpdateRequestDTO.getCategoryId());
        return productMapper.toResponseDTO(updatedProduct);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
