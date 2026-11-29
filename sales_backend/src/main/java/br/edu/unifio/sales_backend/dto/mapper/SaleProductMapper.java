
package br.edu.unifio.sales_backend.dto.mapper;

import br.edu.unifio.sales_backend.dto.request.SaleProductCreateRequestDTO;
import br.edu.unifio.sales_backend.dto.response.SaleProductResponseDTO;
import br.edu.unifio.sales_backend.dto.response.SaleProductListResponseDTO;
import br.edu.unifio.sales_backend.entity.Sale;
import br.edu.unifio.sales_backend.entity.Product;
import br.edu.unifio.sales_backend.entity.SaleProduct;
import br.edu.unifio.sales_backend.repository.SaleRepository;
import br.edu.unifio.sales_backend.repository.ProductRepository;
import br.edu.unifio.sales_backend.repository.SaleProductRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SaleProductMapper {

    private final SaleRepository saleRepository;
    private final ProductRepository productRepository;
    private final SaleProductRepository saleProductRepository;

    public SaleProductMapper(
            SaleRepository saleRepository,
            ProductRepository productRepository,
            SaleProductRepository saleProductRepository) {

        this.saleRepository = saleRepository;
        this.productRepository = productRepository;
        this.saleProductRepository = saleProductRepository;
    }


    public SaleProduct toEntity(SaleProductCreateRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        Sale sale = saleRepository.findById(dto.getSaleId())
                .orElseThrow(() ->
                        new RuntimeException("Venda não encontrada"));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() ->
                        new RuntimeException("Produto não encontrado"));

        SaleProduct saleProduct = new SaleProduct();

        saleProduct.setSale(sale);
        saleProduct.setProduct(product);
        saleProduct.setQuantity(dto.getQuantity());
        saleProduct.setUnityPrice(dto.getUnitPrice());

        saleProduct.setTotalAmount(
                dto.getQuantity().multiply(dto.getUnitPrice())
        );

        return saleProduct;
    }


    public SaleProductResponseDTO toResponseDTO(SaleProduct saleProduct) {

        if (saleProduct == null) {
            return null;
        }

        return new SaleProductResponseDTO(
                saleProduct.getId(),
                saleProduct.getSale().getId(),
                saleProduct.getProduct().getId(),
                saleProduct.getQuantity(),
                saleProduct.getUnityPrice(),
                saleProduct.getTotalAmount()
        );
    }


    public SaleProductListResponseDTO toListResponseDTO(List<SaleProduct> saleProducts) {

        List<SaleProductResponseDTO> items = saleProducts.stream()
                .map(this::toResponseDTO)
                .toList();

        return new SaleProductListResponseDTO(items.size(), items);
    }


}
