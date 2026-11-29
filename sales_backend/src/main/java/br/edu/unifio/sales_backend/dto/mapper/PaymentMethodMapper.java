package br.edu.unifio.sales_backend.dto.mapper;

import br.edu.unifio.sales_backend.dto.response.PaymentMethodListResponseDTO;
import br.edu.unifio.sales_backend.dto.request.PaymentMethodCreateRequestDTO;
import br.edu.unifio.sales_backend.dto.response.PaymentMethodResponseDTO;
import br.edu.unifio.sales_backend.entity.PaymentMethod;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PaymentMethodMapper {
    public PaymentMethod toEntity(PaymentMethodCreateRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        PaymentMethod paymentMethod = new PaymentMethod();

        paymentMethod.setName(dto.getName());
        paymentMethod.setDescription(dto.getDescription());
        paymentMethod.setIsActive(dto.getIsActive());

        return paymentMethod;
    }


    public PaymentMethodResponseDTO toResponseDTO(PaymentMethod paymentMethod) {
        if (paymentMethod == null) {
            return null;
        }

        return new PaymentMethodResponseDTO(
                paymentMethod.getId(),
                paymentMethod.getName(),
                paymentMethod.getDescription()
        );
    }


    public PaymentMethodListResponseDTO toListResponseDTO(
            List<PaymentMethod> paymentMethods) {

        List<PaymentMethodResponseDTO> items = paymentMethods.stream()
                .map(this::toResponseDTO)
                .toList();

        return new PaymentMethodListResponseDTO(items.size(), items);
    }
}
