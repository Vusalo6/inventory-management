package records.RequestRecords;

import com.vusal.inventory_management.ProductStatus;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        BigDecimal price,
        Integer stockQuantity,
        ProductStatus productStatus,

        Long categoryId,
        String categoryName,

        Long supplierId,
        String supplierName
) {
}
