package com.ua.autoparts.web;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record PartRequest(@NotBlank String name, String brand, @NotBlank String category,
                          String partNumber, @NotNull @Positive BigDecimal price,
                          int stock, String description) {}
