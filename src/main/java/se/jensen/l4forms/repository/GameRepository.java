package se.jensen.l4forms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.jensen.l4forms.model.Game;

public interface GameRepository extends JpaRepository<Game, Long> {
}
