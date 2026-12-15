package se.jensen.l4forms.form;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import se.jensen.l4forms.model.Game;

import java.math.BigDecimal;

/**
 * Formulärobjekt: innehåller de värden som användaren skickar från webbläsaren.
 * Det är separat från JPA-entiteten som representerar den lagrade posten.
 */
public class GameForm {

    @NotBlank(message = "Ange en titel.")
    @Size(max = 100, message = "Titeln får innehålla högst 100 tecken.")
    private String title;

    @NotBlank(message = "Ange en genre.")
    @Size(max = 50, message = "Genren får innehålla högst 50 tecken.")
    private String genre;

    @NotBlank(message = "Ange en plattform.")
    @Size(max = 80, message = "Plattformen får innehålla högst 80 tecken.")
    private String platform;

    @NotBlank(message = "Ange en beskrivning.")
    @Size(max = 1000, message = "Beskrivningen får innehålla högst 1000 tecken.")
    private String description;

    @NotNull(message = "Ange ett pris.")
    @DecimalMin(value = "0.01", message = "Priset måste vara minst 0,01.")
    @Digits(integer = 6, fraction = 2, message = "Ange ett pris med högst två decimaler.")
    private BigDecimal price;

    private boolean featured;

    public GameForm() {
    }

    public static GameForm from(Game game) {
        GameForm form = new GameForm();
        form.setTitle(game.getTitle());
        form.setGenre(game.getGenre());
        form.setPlatform(game.getPlatform());
        form.setDescription(game.getDescription());
        form.setPrice(game.getPrice());
        form.setFeatured(game.isFeatured());
        return form;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getPlatform() {
        return platform;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isFeatured() {
        return featured;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setFeatured(boolean featured) {
        this.featured = featured;
    }
}
