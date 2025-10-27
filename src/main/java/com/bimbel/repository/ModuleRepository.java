package com.bimbel.repository;

import com.bimbel.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    List<Module> findByIsActiveTrue();
    List<Module> findByType(String type);
    List<Module> findBySubject(String subject);
}
