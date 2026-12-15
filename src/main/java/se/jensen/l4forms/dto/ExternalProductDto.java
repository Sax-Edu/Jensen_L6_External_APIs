package se.jensen.l4forms.dto;

import java.math.BigDecimal;

public record ExternalProductDto(
        Long id,
        String title,
        BigDecimal price,
        String category,
        String description,
        String image) {
}
