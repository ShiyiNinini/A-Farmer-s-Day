package game.backend.repository;

import game.backend.domain.GameSave;

import java.util.Optional;

public interface GameSaveRepository {
    GameSave save(GameSave save);

    Optional<GameSave> findByGameId(String gameId);
}
