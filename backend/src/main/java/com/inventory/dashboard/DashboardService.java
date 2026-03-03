package com.inventory.dashboard;

import com.inventory.product.ProductRepository;
import com.inventory.production.ProductionService;
import com.inventory.production.dto.ProductionSuggestionResponseDto;
import com.inventory.rawmaterial.RawMaterialRepository;

import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;

@ApplicationScoped
public class DashboardService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;
    private final ProductionService productionService;

    public DashboardService(ProductRepository productRepository,
                            RawMaterialRepository rawMaterialRepository,
                            ProductionService productionService) {
        this.productRepository = productRepository;
        this.rawMaterialRepository = rawMaterialRepository;
        this.productionService = productionService;
    }

    /**
     * Returns counts and totals for the dashboard. Estimated production value
     * is taken from the production suggestion (limit 1000).
     */
    public DashboardStatsDto getStats() {
        DashboardStatsDto dto = new DashboardStatsDto();
        dto.setProductCount(productRepository.countAllActive());
        dto.setRawMaterialCount(rawMaterialRepository.countAllActive());
        BigDecimal totalStock = rawMaterialRepository.sumStockQuantity();
        dto.setTotalStockUnits(totalStock != null ? totalStock : BigDecimal.ZERO);

        ProductionSuggestionResponseDto suggestion = productionService.getSuggestion(1000);
        dto.setEstimatedProductionValue(suggestion.getTotalProductionValue() != null
                ? suggestion.getTotalProductionValue()
                : BigDecimal.ZERO);
        return dto;
    }
}
