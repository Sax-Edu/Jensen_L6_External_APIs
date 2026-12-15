package se.jensen.l4forms.controller;

import jakarta.validation.Valid;
import se.jensen.l4forms.dto.GameRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import se.jensen.l4forms.form.GameForm;
import se.jensen.l4forms.model.Game;
import se.jensen.l4forms.service.GameService;

@Controller
@RequestMapping("/games")
public class GamePageController {

    private final GameService gameService;

    public GamePageController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public String listGames(Model model) {
        model.addAttribute("games", gameService.findAll());
        return "games/list";
    }

    @GetMapping("/{id}")
    public String gameDetails(@PathVariable Long id, Model model) {
        Game game = gameService.findById(id).orElse(null);
        if (game == null) {
            model.addAttribute("requestedId", id);
            return "games/not-found";
        }
        model.addAttribute("game", game);
        return "games/detail";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("gameForm", new GameForm());
        addFormMetadata(model, "Lägg till spel", "/games", "Spara spel", false, null);
        return "games/form";
    }

    @PostMapping
    public String createGame(
            @Valid @ModelAttribute("gameForm") GameForm gameForm,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            addFormMetadata(model, "Lägg till spel", "/games", "Spara spel", false, null);
            return "games/form";
        }

        Game savedGame = gameService.create(GameRequest.from(gameForm));
        return "redirect:/games/" + savedGame.getId();
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Game game = gameService.findById(id).orElse(null);
        if (game == null) {
            model.addAttribute("requestedId", id);
            return "games/not-found";
        }

        model.addAttribute("gameForm", GameForm.from(game));
        addFormMetadata(model, "Redigera spel", "/games/" + id + "/edit", "Spara ändringar", true, id);
        return "games/form";
    }

    @PostMapping("/{id}/edit")
    public String updateGame(
            @PathVariable Long id,
            @Valid @ModelAttribute("gameForm") GameForm gameForm,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            addFormMetadata(model, "Redigera spel", "/games/" + id + "/edit", "Spara ändringar", true, id);
            return "games/form";
        }

        Game updatedGame = gameService.update(id, GameRequest.from(gameForm)).orElse(null);
        if (updatedGame == null) {
            model.addAttribute("requestedId", id);
            return "games/not-found";
        }

        return "redirect:/games/" + updatedGame.getId();
    }

    @PostMapping("/{id}/delete")
    public String deleteGame(@PathVariable Long id, Model model) {
        if (!gameService.delete(id)) {
            model.addAttribute("requestedId", id);
            return "games/not-found";
        }
        return "redirect:/games";
    }

    private void addFormMetadata(Model model, String title, String action,
                                 String submitLabel, boolean editing, Long gameId) {
        model.addAttribute("formTitle", title);
        model.addAttribute("formAction", action);
        model.addAttribute("submitLabel", submitLabel);
        model.addAttribute("editing", editing);
        model.addAttribute("gameId", gameId);
    }
}
