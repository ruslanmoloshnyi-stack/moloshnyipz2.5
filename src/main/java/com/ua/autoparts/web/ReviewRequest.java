package com.ua.autoparts.web;
import jakarta.validation.constraints.*;
public record ReviewRequest(@NotBlank String author, @Min(1) @Max(5) int rating, @NotBlank String text) {}
