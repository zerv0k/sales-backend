package br.edu.unifio.sales_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.unifio.sales_backend.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}
