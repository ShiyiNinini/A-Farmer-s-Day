package game.backend.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import game.backend.domain.GameSave;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaGameSaveRepository implements GameSaveRepository {
    private final JpaGameSaveEntityRepository repository;
    private final ObjectMapper objectMapper;

    public JpaGameSaveRepository(JpaGameSaveEntityRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public GameSave save(GameSave save) {
        try {
            repository.save(new JpaGameSaveEntity(save.getGameId(), objectMapper.writeValueAsString(save)));
            return save;
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Unable to serialize game save.", exception);
        }
    }

    @Override
    public Optional<GameSave> findByGameId(String gameId) {
        return repository.findById(gameId).map(entity -> {
            try {
                return objectMapper.readValue(entity.getPayload(), GameSave.class);
            } catch (JsonProcessingException exception) {
                throw new IllegalStateException("Unable to deserialize game save.", exception);
            }
        });
    }
}
