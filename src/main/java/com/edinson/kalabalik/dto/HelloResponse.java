package com.edinson.kalabalik.dto;

import java.time.OffsetDateTime;

public record HelloResponse(String message, OffsetDateTime databaseTime) {
}
