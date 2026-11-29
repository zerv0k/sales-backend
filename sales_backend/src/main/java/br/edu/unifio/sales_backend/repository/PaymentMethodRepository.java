package br.edu.unifio.sales_backend.repository;

import br.edu.unifio.sales_backend.entity.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {

}
