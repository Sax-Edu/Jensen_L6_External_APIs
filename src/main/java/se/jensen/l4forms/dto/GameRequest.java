package se.jensen.l4forms.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

import se.jensen.l4forms.form.GameForm;

public record GameRequest(
        @NotBlank @Size(max = 100) String title,
        @NotBlank @Size(max = 50) String genre,
        @NotBlank @Size(max = 80) String platform,
        @NotBlank @Size(max = 1000) String description,
        @NotNull @DecimalMin("0.01") @Digits(integer = 6, fraction = 2) BigDecimal price,
        @NotNull Boolean featured) {
    public static GameRequest from(GameForm f) {
        return new GameRequest(f.getTitle(), f.getGenre(), f.getPlatform(),
                f.getDescription(), f.getPrice(), f.isFeatured());
    }
}
