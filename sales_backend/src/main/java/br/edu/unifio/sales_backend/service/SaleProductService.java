package br.edu.unifio.sales_backend.service;

import br.edu.unifio.sales_backend.dto.mapper.SaleProductMapper;
import br.edu.unifio.sales_backend.dto.request.SaleProductCreateRequestDTO;
import br.edu.unifio.sales_backend.entity.SaleProduct;
import br.edu.unifio.sales_backend.exception.ResourceNotFoundException;
import br.edu.unifio.sales_backend.repository.SaleProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaleProductService {

    private final SaleProductRepository saleProductRepository;
    private final SaleProductMapper saleProductMapper;

    public SaleProductService(
            SaleProductRepository saleProductRepository,
            SaleProductMapper saleProductMapper) {

        this.saleProductRepository = saleProductRepository;
        this.saleProductMapper = saleProductMapper;
    }

    public List<SaleProduct> findAll() {
        return saleProductRepository.findAll();
    }

    public SaleProduct findById(Long id) {
        return saleProductRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Sale product not found with id: " + id
                        ));
    }

    public SaleProduct create(SaleProductCreateRequestDTO dto) {

        SaleProduct saleProduct = saleProductMapper.toEntity(dto);

        return saleProductRepository.save(saleProduct);
    }

    public SaleProduct update(Long id, SaleProductCreateRequestDTO dto) {

        SaleProduct existingSaleProduct = findById(id);

        SaleProduct updatedSaleProduct = saleProductMapper.toEntity(dto);

        existingSaleProduct.setSale(updatedSaleProduct.getSale());
        existingSaleProduct.setProduct(updatedSaleProduct.getProduct());
        existingSaleProduct.setQuantity(updatedSaleProduct.getQuantity());
        existingSaleProduct.setUnityPrice(updatedSaleProduct.getUnityPrice());
        existingSaleProduct.setTotalAmount(updatedSaleProduct.getTotalAmount());

        return saleProductRepository.save(existingSaleProduct);
    }

    public void delete(Long id) {
        SaleProduct saleProduct = findById(id);
        saleProductRepository.delete(saleProduct);
    }
}
