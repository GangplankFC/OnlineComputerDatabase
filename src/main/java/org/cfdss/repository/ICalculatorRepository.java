package org.cfdss.repository;

import org.cfdss.entity.Calculator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICalculatorRepository extends JpaRepository<Calculator, Integer> {
}
