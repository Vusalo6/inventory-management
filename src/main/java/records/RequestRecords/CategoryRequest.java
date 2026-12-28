package records.RequestRecords;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
        @NotBlank
        @Size(min = 3 ,max = 15 , message = "CategoryName must be 3-15 characters")
        String name
) {
}
