package org.cfdss.repository;

import org.cfdss.entity.Calculator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICalculatorRepository extends JpaRepository<Calculator, Integer> {
    List<Calculator> findByCpuContainingIgnoreCaseAndMotherboardContainingIgnoreCaseAndRamContainingIgnoreCase(
            String cpu,
            String motherboard,
            String ram
    );
}
