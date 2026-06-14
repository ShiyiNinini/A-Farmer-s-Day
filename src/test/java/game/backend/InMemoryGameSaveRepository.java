package game.backend;

import game.backend.domain.GameSave;
import game.backend.repository.GameSaveRepository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

class InMemoryGameSaveRepository implements GameSaveRepository {
    private final Map<String, GameSave> saves = new LinkedHashMap<>();

    @Override
    public GameSave save(GameSave save) {
        saves.put(save.getGameId(), save);
        return save;
    }

    @Override
    public Optional<GameSave> findByGameId(String gameId) {
        return Optional.ofNullable(saves.get(gameId));
    }
}
