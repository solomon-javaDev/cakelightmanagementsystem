package io.sol.cakelightmanagementsystem.catalogue.service;

import io.sol.cakelightmanagementsystem.catalogue.domain.CakeSpecification;
import io.sol.cakelightmanagementsystem.catalogue.domain.ResaleItem;
import io.sol.cakelightmanagementsystem.catalogue.repository.CakeSpecificationRepository;
import io.sol.cakelightmanagementsystem.catalogue.repository.ResaleItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 *A catalogue a complete list of items, typically one in alphabetical or other systematic order.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CatalogueService {

    private final CakeSpecificationRepository cakeSpecificationRepository;
    private final ResaleItemRepository resaleItemRepository;

    public List<CakeSpecification> getActiveCakeSpecifications() {
        return cakeSpecificationRepository.findAllByActiveTrue();
    }

    public List<ResaleItem> getActiveResaleItems() {
        return resaleItemRepository.findAllByActiveTrue();
    }

    @Transactional
    public void createCakeSpecification(CakeSpecification specification) {
        cakeSpecificationRepository.save(specification);
    }

    @Transactional
    public void createResaleItem(ResaleItem item) {
        resaleItemRepository.save(item);
    }
}
