package br.edu.unifio.sales_backend.service;

import br.edu.unifio.sales_backend.entity.Sale;
import br.edu.unifio.sales_backend.exception.ResourceNotFoundException;
import br.edu.unifio.sales_backend.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;

    public SaleService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    public List<Sale> findAll() {
        return saleRepository.findAll();
    }

    public Sale findById(Long id) {
        return saleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sale not found with id: " + id
                        ));
    }

    public Sale create(Sale sale) {
        return saleRepository.save(sale);
    }

    public Sale update(Sale sale) {

        Sale existingSale = findById(sale.getId());

        existingSale.setPaymentMethodId(sale.getPaymentMethodId());
        existingSale.setSubtotal(sale.getSubtotal());
        existingSale.setCreatedAt(sale.getCreatedAt());

        return saleRepository.save(existingSale);
    }

    public void delete(Long id) {
        Sale sale = findById(id);
        saleRepository.delete(sale);
    }
}
