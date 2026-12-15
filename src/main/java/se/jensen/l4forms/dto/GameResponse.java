package se.jensen.l4forms.dto;

import java.math.BigDecimal;

import se.jensen.l4forms.model.Game;

public record GameResponse(Long id, String title, String genre, String platform,
                           String description, BigDecimal price, boolean featured) {
    public static GameResponse from(Game g) {
        return new GameResponse(g.getId(), g.getTitle(), g.getGenre(), g.getPlatform(),
                g.getDescription(), g.getPrice(), g.isFeatured());
    }
}
