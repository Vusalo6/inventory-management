package com.vusal.inventory_management;

import java.time.LocalDateTime;

public record ExceptionData(int status, String message, LocalDateTime dateTime) {
}
