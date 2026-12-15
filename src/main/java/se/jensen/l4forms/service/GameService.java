package se.jensen.l4forms.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import se.jensen.l4forms.dto.GameRequest;
import org.springframework.transaction.annotation.Transactional;
import se.jensen.l4forms.model.Game;
import se.jensen.l4forms.repository.GameRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> findAll() {
        return gameRepository.findAll(Sort.by("title"));
    }

    public Optional<Game> findById(Long id) {
        return gameRepository.findById(id);
    }

    public Game create(GameRequest request) {
        Game game = new Game();
        copyRequestToGame(request, game);
        return gameRepository.save(game);
    }

    public Optional<Game> update(Long id, GameRequest request) {
        return gameRepository.findById(id).map(game -> {
            copyRequestToGame(request, game);
            return gameRepository.save(game);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        return gameRepository.findById(id).map(game -> {
            gameRepository.delete(game);
            return true;
        }).orElse(false);
    }

    private void copyRequestToGame(GameRequest request, Game game) {
        game.setTitle(request.title());
        game.setGenre(request.genre());
        game.setPlatform(request.platform());
        game.setDescription(request.description());
        game.setPrice(request.price());
        game.setFeatured(request.featured());
    }
}
