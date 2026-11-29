package br.edu.unifio.sales_backend.service;

import br.edu.unifio.sales_backend.entity.PaymentMethod;
import br.edu.unifio.sales_backend.exception.ResourceNotFoundException;
import br.edu.unifio.sales_backend.repository.PaymentMethodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentMethodService {

    private final PaymentMethodRepository paymentMethodRepository;

    public PaymentMethodService(PaymentMethodRepository paymentMethodRepository) {
        this.paymentMethodRepository = paymentMethodRepository;
    }

    public List<PaymentMethod> findAll() {
        return paymentMethodRepository.findAll();
    }

    public PaymentMethod findById(Long id) {
        return paymentMethodRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment method not found with id: " + id
                        ));
    }

    public PaymentMethod create(PaymentMethod paymentMethod) {
        return paymentMethodRepository.save(paymentMethod);
    }

    public PaymentMethod update(PaymentMethod paymentMethod) {

        PaymentMethod existingPaymentMethod = findById(paymentMethod.getId());

        existingPaymentMethod.setName(paymentMethod.getName());
        existingPaymentMethod.setDescription(paymentMethod.getDescription());
        existingPaymentMethod.setIsActive(paymentMethod.getIsActive());

        return paymentMethodRepository.save(existingPaymentMethod);
    }

    public void delete(Long id) {
        PaymentMethod paymentMethod = findById(id);
        paymentMethodRepository.delete(paymentMethod);
    }
}
