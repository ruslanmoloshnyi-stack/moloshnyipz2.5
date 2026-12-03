package com.ua.autoparts.web;
import com.ua.autoparts.domain.Part;
import java.math.BigDecimal;
public record PartCardDto(Long id, String name, String brand, String category, BigDecimal price, int stock) {
    public static PartCardDto from(Part part) {
        return new PartCardDto(part.id(), part.name(), part.brand(), part.category(), part.price(), part.stock());
    }
}
