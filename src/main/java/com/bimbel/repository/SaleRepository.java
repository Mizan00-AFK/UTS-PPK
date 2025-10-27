package com.bimbel.repository;

import com.bimbel.entity.Sale;
import com.bimbel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByUser(User user);
    List<Sale> findByStatus(String status);
}
