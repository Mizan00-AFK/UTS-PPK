package com.bimbel.service;

import com.bimbel.dto.ModuleDTO;
import com.bimbel.entity.Module;
import com.bimbel.repository.ModuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {
    @Autowired
    private ModuleRepository moduleRepository;

    public List<ModuleDTO> getAllModules() {
        return moduleRepository.findByIsActiveTrue()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ModuleDTO getModuleById(Long id) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modul tidak ditemukan"));
        return convertToDTO(module);
    }

    public List<ModuleDTO> getModulesByType(String type) {
        return moduleRepository.findByType(type)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<ModuleDTO> getModulesBySubject(String subject) {
        return moduleRepository.findBySubject(subject)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ModuleDTO createModule(ModuleDTO moduleDTO) {
        Module module = new Module();
        module.setName(moduleDTO.getName());
        module.setDescription(moduleDTO.getDescription());
        module.setType(moduleDTO.getType());
        module.setSubject(moduleDTO.getSubject());
        module.setPrice(moduleDTO.getPrice());
        module.setStock(moduleDTO.getStock());
        module.setIsActive(true);

        Module savedModule = moduleRepository.save(module);
        return convertToDTO(savedModule);
    }

    public ModuleDTO updateModule(Long id, ModuleDTO moduleDTO) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modul tidak ditemukan"));

        module.setName(moduleDTO.getName());
        module.setDescription(moduleDTO.getDescription());
        module.setType(moduleDTO.getType());
        module.setSubject(moduleDTO.getSubject());
        module.setPrice(moduleDTO.getPrice());
        module.setStock(moduleDTO.getStock());

        Module updatedModule = moduleRepository.save(module);
        return convertToDTO(updatedModule);
    }

    public void deleteModule(Long id) {
        Module module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modul tidak ditemukan"));
        module.setIsActive(false);
        moduleRepository.save(module);
    }

    private ModuleDTO convertToDTO(Module module) {
        return new ModuleDTO(
                module.getId(),
                module.getName(),
                module.getDescription(),
                module.getType(),
                module.getSubject(),
                module.getPrice(),
                module.getStock(),
                module.getIsActive(),
                module.getCreatedAt(),
                module.getUpdatedAt()
        );
    }
}
