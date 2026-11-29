package br.edu.unifio.sales_backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.unifio.sales_backend.entity.Category;
import br.edu.unifio.sales_backend.entity.Product;
import br.edu.unifio.sales_backend.exception.ResourceNotFoundException;
import br.edu.unifio.sales_backend.repository.CategoryRepository;
import br.edu.unifio.sales_backend.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public Product create(Product product, Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
        
        product.setCategory(category);
        return productRepository.save(product);
    }


    public Product update(Product product, Long categoryId) {

        Product existingProduct = findById(product.getId());

        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Category not found with id: " + categoryId
                    ));

            existingProduct.setCategory(category);
        }

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setActive(product.isActive());
        existingProduct.setValue(product.getValue());

        return productRepository.save(existingProduct);
    }


    public void delete(Long id) {
        Product product = findById(id);
        productRepository.delete(product);
    }
}
