package records;

import java.time.LocalDateTime;

public record ExceptionData(int status, String message, LocalDateTime dateTime) {
}
