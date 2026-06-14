package game.backend.save;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import game.backend.engine.EngineGameSession;
import game.backend.engine.EngineGameSessionRegistry;
import game.backend.engine.dto.EngineGameStateDto;
import game.backend.save.dto.GameSaveDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameSaveService {
    private static final TypeReference<List<String>> COMMAND_LIST = new TypeReference<>() {
    };

    private final GameSaveRepository repository;
    private final EngineGameSessionRegistry registry;
    private final ObjectMapper objectMapper;

    public GameSaveService(GameSaveRepository repository, EngineGameSessionRegistry registry, ObjectMapper objectMapper) {
        this.repository = repository;
        this.registry = registry;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public GameSaveDto save(String sessionId, String name) {
        EngineGameSession session = registry.get(sessionId);
        EngineGameStateDto state = session.snapshot();
        List<String> commands = session.commandHistory();
        GameSave save = new GameSave(normalizeName(name), state.turn(), commands.size(), writeCommands(commands));
        return toDto(repository.save(save));
    }

    @Transactional(readOnly = true)
    public List<GameSaveDto> list() {
        return repository.findAllByOrderByUpdatedAtDesc().stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public EngineGameStateDto load(long saveId) {
        GameSave save = repository.findById(saveId)
                .orElseThrow(() -> new IllegalArgumentException("Game save not found: " + saveId));
        EngineGameSession session = registry.create();
        for (String command : readCommands(save.getCommandHistoryJson())) {
            session.execute(command);
        }
        return session.snapshot();
    }

    private String normalizeName(String name) {
        if (name == null || name.isBlank()) {
            return "A Farmer's Day Save";
        }
        return name.trim();
    }

    private String writeCommands(List<String> commands) {
        try {
            return objectMapper.writeValueAsString(commands);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Could not serialize save command history", exception);
        }
    }

    private List<String> readCommands(String json) {
        try {
            return objectMapper.readValue(json, COMMAND_LIST);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Could not read save command history", exception);
        }
    }

    private GameSaveDto toDto(GameSave save) {
        return new GameSaveDto(
                save.getId(),
                save.getName(),
                save.getTurn(),
                save.getCommandCount(),
                save.getCreatedAt(),
                save.getUpdatedAt()
        );
    }
}
