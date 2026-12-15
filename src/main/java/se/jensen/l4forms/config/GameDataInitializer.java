package se.jensen.l4forms.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import se.jensen.l4forms.model.Game;
import se.jensen.l4forms.repository.GameRepository;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class GameDataInitializer {

    @Bean
    CommandLineRunner seedGames(GameRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Game game1 = new Game();
                game1.setTitle("Hollow Knight");
                game1.setGenre("Metroidvania");
                game1.setPlatform("PC / Switch");
                game1.setDescription("Utforska ett stort kungarike under ytan.");
                game1.setPrice(new BigDecimal("149.00"));
                game1.setFeatured(true);

                Game game2 = new Game();
                game2.setTitle("Stardew Valley");
                game2.setGenre("Simulation");
                game2.setPlatform("PC / Konsol");
                game2.setDescription("Bygg upp en gård och lär känna byborna.");
                game2.setPrice(new BigDecimal("129.00"));
                game2.setFeatured(false);

                Game game3 = new Game();
                game3.setTitle("Celeste");
                game3.setGenre("Platformer");
                game3.setPlatform("PC / Switch / PlayStation");
                game3.setDescription("Hjälp Madeline att bestiga ett berg.");
                game3.setPrice(new BigDecimal("199.00"));
                game3.setFeatured(true);

                repository.saveAll(List.of(game1, game2, game3));
            }
        };
    }
}
