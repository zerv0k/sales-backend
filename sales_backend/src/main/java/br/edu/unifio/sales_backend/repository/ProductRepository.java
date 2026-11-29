package br.edu.unifio.sales_backend.repository;

import br.edu.unifio.sales_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long> {

}
