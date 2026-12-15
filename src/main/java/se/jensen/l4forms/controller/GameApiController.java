package se.jensen.l4forms.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se.jensen.l4forms.dto.*;
import se.jensen.l4forms.service.GameService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameApiController {
    private final GameService gameService;

    public GameApiController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<GameResponse> getAllGames() {
        return gameService.findAll().stream().map(GameResponse::from).toList();
    }

    @GetMapping("/{id}")
    public GameResponse getGame(@PathVariable Long id) {
        return gameService.findById(id).map(GameResponse::from)
                .orElseThrow(() -> new GameNotFoundException(id));
    }

    @PostMapping
    public ResponseEntity<GameResponse> create(@Valid @RequestBody GameRequest request) {
        GameResponse saved = GameResponse.from(gameService.create(request));
        return ResponseEntity.created(URI.create("/api/games/" + saved.id())).body(saved);
    }

    @PutMapping("/{id}")
    public GameResponse update(@PathVariable Long id, @Valid @RequestBody GameRequest request) {
        return gameService.update(id, request).map(GameResponse::from)
                .orElseThrow(() -> new GameNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!gameService.delete(id)) throw new GameNotFoundException(id);
        return ResponseEntity.noContent().build();
    }
}
