package br.edu.unifio.sales_backend.repository;

import br.edu.unifio.sales_backend.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {

}
