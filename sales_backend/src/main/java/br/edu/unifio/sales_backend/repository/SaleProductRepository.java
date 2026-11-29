package br.edu.unifio.sales_backend.repository;

import br.edu.unifio.sales_backend.entity.SaleProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleProductRepository extends JpaRepository<SaleProduct, Long> {

}
