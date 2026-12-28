package records.RequestRecords;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank()
        @Size(min = 3, max = 15, message = "Product name must be 3-15 characters")
        String name,

        @NotNull
        Long categoryId,
        @NotNull
        Long supplierId,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal price,

        @PositiveOrZero
        @NotNull
        Integer stockQuantity

) {
}
