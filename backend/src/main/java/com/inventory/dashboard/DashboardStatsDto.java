package com.inventory.dashboard;

public class DashboardStatsDto {

    private long productCount;
    private long rawMaterialCount;
    private java.math.BigDecimal totalStockUnits;
    private java.math.BigDecimal estimatedProductionValue;

    public long getProductCount() {
        return productCount;
    }

    public void setProductCount(long productCount) {
        this.productCount = productCount;
    }

    public long getRawMaterialCount() {
        return rawMaterialCount;
    }

    public void setRawMaterialCount(long rawMaterialCount) {
        this.rawMaterialCount = rawMaterialCount;
    }

    public java.math.BigDecimal getTotalStockUnits() {
        return totalStockUnits;
    }

    public void setTotalStockUnits(java.math.BigDecimal totalStockUnits) {
        this.totalStockUnits = totalStockUnits;
    }

    public java.math.BigDecimal getEstimatedProductionValue() {
        return estimatedProductionValue;
    }

    public void setEstimatedProductionValue(java.math.BigDecimal estimatedProductionValue) {
        this.estimatedProductionValue = estimatedProductionValue;
    }
}
