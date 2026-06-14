package game.backend;

import game.backend.engine.EngineGameSession;
import game.backend.engine.EngineGameSessionFactory;
import game.backend.engine.dto.EngineActionDto;
import game.backend.engine.dto.EngineGameStateDto;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EngineGameSessionTest {
    @Test
    void startsOriginalMapWithPlayerAndActionMenu() {
        EngineGameSession session = new EngineGameSessionFactory().createSession();

        EngineGameStateDto state = session.snapshot();

        assertThat(state.mapName()).isEqualTo("Valley of the Inheritree");
        assertThat(state.width()).isEqualTo(42);
        assertThat(state.height()).isEqualTo(15);
        assertThat(state.player().displayChar()).isEqualTo('@');
        assertThat(state.actions()).extracting(EngineActionDto::key).contains("8", "2", "4", "6");
    }
}
