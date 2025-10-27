package com.bimbel.service;

import com.bimbel.dto.SaleDTO;
import com.bimbel.entity.Module;
import com.bimbel.entity.Sale;
import com.bimbel.entity.User;
import com.bimbel.repository.ModuleRepository;
import com.bimbel.repository.SaleRepository;
import com.bimbel.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SaleService {
    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    public SaleDTO createSale(String email, Long moduleId, Integer quantity) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new RuntimeException("Modul tidak ditemukan"));

        if (module.getStock() < quantity) {
            throw new RuntimeException("Stok modul tidak cukup");
        }

        Sale sale = new Sale();
        sale.setUser(user);
        sale.setModule(module);
        sale.setQuantity(quantity);
        sale.setTotalPrice(module.getPrice().multiply(BigDecimal.valueOf(quantity)));
        sale.setStatus("PENDING");

        // Kurangi stok
        module.setStock(module.getStock() - quantity);
        moduleRepository.save(module);

        Sale savedSale = saleRepository.save(sale);
        return convertToDTO(savedSale);
    }

    public List<SaleDTO> getUserSales(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        return saleRepository.findByUser(user)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<SaleDTO> getAllSales() {
        return saleRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<SaleDTO> getSalesByStatus(String status) {
        return saleRepository.findByStatus(status)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public SaleDTO updateSaleStatus(Long saleId, String status) {
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new RuntimeException("Penjualan tidak ditemukan"));

        sale.setStatus(status);
        Sale updatedSale = saleRepository.save(sale);
        return convertToDTO(updatedSale);
    }

    private SaleDTO convertToDTO(Sale sale) {
        return new SaleDTO(
                sale.getId(),
                sale.getUser().getId(),
                sale.getUser().getEmail(),
                sale.getModule().getId(),
                sale.getModule().getName(),
                sale.getQuantity(),
                sale.getTotalPrice(),
                sale.getStatus(),
                sale.getCreatedAt(),
                sale.getUpdatedAt()
        );
    }
}
