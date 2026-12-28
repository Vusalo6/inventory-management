package records.RequestRecords;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.aspectj.weaver.ast.Not;

public record SupplierRecord(
        @NotBlank
        String name,

        @NotBlank
        @Email
        @Size(min = 3, max =20, message = "Email must be 3-20 characters")
        String email,

        @NotBlank
        @Size(min =7 ,max =15,message ="Number must be 7-15 characters" )
        String number,

        @NotBlank
        @Size(min=4, max =35 )
        String address
) {
}
