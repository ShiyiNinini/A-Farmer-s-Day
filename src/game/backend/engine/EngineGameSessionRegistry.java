package game.backend.engine;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class EngineGameSessionRegistry {
    private final EngineGameSessionFactory factory = new EngineGameSessionFactory();
    private final Map<String, EngineGameSession> sessions = new ConcurrentHashMap<>();

    public EngineGameSession create() {
        EngineGameSession session = factory.createSession();
        sessions.put(session.sessionId(), session);
        return session;
    }

    public EngineGameSession get(String sessionId) {
        EngineGameSession session = sessions.get(sessionId);
        if (session == null) {
            throw new IllegalArgumentException("Game session not found: " + sessionId);
        }
        return session;
    }
}
