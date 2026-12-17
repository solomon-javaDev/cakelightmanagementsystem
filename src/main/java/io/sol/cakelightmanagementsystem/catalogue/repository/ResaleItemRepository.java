package io.sol.cakelightmanagementsystem.catalogue.repository;

import io.sol.cakelightmanagementsystem.catalogue.domain.ResaleItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResaleItemRepository extends JpaRepository<ResaleItem, Long> {
    List<ResaleItem> findAllByActiveTrue();
    Optional<ResaleItem> findBySku(String sku);
}
