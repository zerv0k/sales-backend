package br.edu.unifio.sales_backend.dto.mapper;

import br.edu.unifio.sales_backend.dto.response.SaleListResponseDTO;
import java.util.List;
import br.edu.unifio.sales_backend.dto.request.SaleCreateRequestDTO;
import br.edu.unifio.sales_backend.dto.response.SaleResponseDTO;
import br.edu.unifio.sales_backend.entity.PaymentMethod;
import br.edu.unifio.sales_backend.entity.Sale;
import br.edu.unifio.sales_backend.repository.PaymentMethodRepository;
import org.springframework.stereotype.Component;

@Component
public class SaleMapper {

    private final PaymentMethodRepository paymentMethodRepository;

    public SaleMapper(PaymentMethodRepository paymentMethodRepository) {
        this.paymentMethodRepository = paymentMethodRepository;
    }

    public Sale toEntity(SaleCreateRequestDTO dto) {

        if (dto == null) {
            return null;
        }

        PaymentMethod paymentMethod = paymentMethodRepository
                .findById(dto.getPaymentMethodId())
                .orElseThrow(() ->
                        new RuntimeException("Forma de pagamento não encontrada"));

        Sale sale = new Sale();

        sale.setPaymentMethodId(paymentMethod);
        sale.setSubtotal(dto.getSubTotal());
        sale.setCreatedAt(dto.getCreatedAt());

        return sale;
    }


    public SaleResponseDTO toResponseDTO(Sale sale) {

        if (sale == null) {
            return null;
        }

        return new SaleResponseDTO(
                sale.getId(),
                sale.getPaymentMethodId().getId(),
                sale.getSubtotal(),
                sale.getCreatedAt()
        );
    }


    public SaleListResponseDTO toListResponseDTO(List<Sale> sales) {

        List<SaleResponseDTO> items = sales.stream()
                .map(this::toResponseDTO)
                .toList();

        return new SaleListResponseDTO(items.size(), items);
    }

}
