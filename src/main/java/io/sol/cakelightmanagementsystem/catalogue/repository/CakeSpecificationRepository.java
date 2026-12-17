package io.sol.cakelightmanagementsystem.catalogue.repository;

import io.sol.cakelightmanagementsystem.catalogue.domain.CakeSpecification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CakeSpecificationRepository extends JpaRepository<CakeSpecification, Long> {
    List<CakeSpecification> findAllByActiveTrue();
}
