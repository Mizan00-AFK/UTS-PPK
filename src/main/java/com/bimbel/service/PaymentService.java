package com.bimbel.service;

import com.bimbel.dto.PaymentDTO;
import com.bimbel.entity.Payment;
import com.bimbel.entity.Sale;
import com.bimbel.repository.PaymentRepository;
import com.bimbel.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private SaleRepository saleRepository;

    public PaymentDTO createPayment(Long saleId, String paymentMethod, String notes) {
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new RuntimeException("Penjualan tidak ditemukan"));

        Payment payment = new Payment();
        payment.setSale(sale);
        payment.setAmount(sale.getTotalPrice());
        payment.setPaymentMethod(paymentMethod);
        payment.setStatus("PENDING");
        payment.setNotes(notes);

        Payment savedPayment = paymentRepository.save(payment);
        return convertToDTO(savedPayment);
    }

    public PaymentDTO getPaymentBySaleId(Long saleId) {
        Payment payment = paymentRepository.findBySaleId(saleId)
                .orElseThrow(() -> new RuntimeException("Pembayaran tidak ditemukan"));
        return convertToDTO(payment);
    }

    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public PaymentDTO updatePaymentStatus(Long paymentId, String status) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Pembayaran tidak ditemukan"));

        payment.setStatus(status);

        // Update sale status jika pembayaran completed
        if ("COMPLETED".equals(status)) {
            Sale sale = payment.getSale();
            sale.setStatus("COMPLETED");
            saleRepository.save(sale);
        }

        Payment updatedPayment = paymentRepository.save(payment);
        return convertToDTO(updatedPayment);
    }

    private PaymentDTO convertToDTO(Payment payment) {
        return new PaymentDTO(
                payment.getId(),
                payment.getSale().getId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getStatus(),
                payment.getNotes(),
                payment.getCreatedAt(),
                payment.getUpdatedAt()
        );
    }
}
