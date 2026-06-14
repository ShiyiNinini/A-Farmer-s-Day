package game.backend;

import game.backend.engine.dto.EngineCommandRequest;
import game.backend.engine.dto.EngineGameStateDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:api-test;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class EngineGameApiIntegrationTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void createsAndFetchesSession() throws Exception {
        EngineGameStateDto created = createGame();

        mockMvc.perform(get("/engine-game/{sessionId}", created.sessionId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sessionId").value(created.sessionId()))
                .andExpect(jsonPath("$.mapName").value("Valley of the Inheritree"));
    }

    @Test
    void invalidSessionReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/engine-game/{sessionId}", "missing-session"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Game session not found: missing-session"));
    }

    @Test
    void invalidCommandIsLoggedWithoutCrashing() throws Exception {
        EngineGameStateDto created = createGame();

        mockMvc.perform(post("/engine-game/{sessionId}/commands", created.sessionId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"key":"not-a-command"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.turn").value(1))
                .andExpect(jsonPath("$.log[1]").value("Invalid action: not-a-command"));
    }

    @Test
    void movementCommandAdvancesTurn() throws Exception {
        EngineGameStateDto created = createGame();

        mockMvc.perform(post("/engine-game/{sessionId}/commands", created.sessionId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"key":"8"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.turn").value(2));
    }

    @Test
    void mapStateExposesSoilAndBlightCorrectly() throws Exception {
        EngineGameStateDto created = createGame();

        assertThat(created.cells())
                .anySatisfy(cell -> {
                    assertThat(cell.displayChar()).isEqualTo('.');
                    assertThat(cell.ground()).isEqualTo("Soil");
                })
                .anySatisfy(cell -> {
                    assertThat(cell.displayChar()).isEqualTo('x');
                    assertThat(cell.ground()).isEqualTo("Blight");
                });
    }

    @Test
    void savesAndLoadsSessionByCommandReplay() throws Exception {
        EngineGameStateDto created = createGame();
        command(created.sessionId(), "8");

        String saveResponse = mockMvc.perform(post("/engine-game/{sessionId}/saves", created.sessionId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Test Save"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Save"))
                .andExpect(jsonPath("$.turn").value(2))
                .andReturn()
                .getResponse()
                .getContentAsString();
        long saveId = JsonTestSupport.readLong(saveResponse, "id");

        mockMvc.perform(get("/engine-game/saves"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(saveId))
                .andExpect(jsonPath("$[0].commandCount").value(1));

        mockMvc.perform(post("/engine-game/saves/{saveId}/load", saveId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.turn").value(2))
                .andExpect(jsonPath("$.actions").isArray());
    }

    @Test
    void healthEndpointReturnsUp() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }

    private EngineGameStateDto createGame() throws Exception {
        String response = mockMvc.perform(post("/engine-game"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return JsonTestSupport.read(response, EngineGameStateDto.class);
    }

    private void command(String sessionId, String key) throws Exception {
        mockMvc.perform(post("/engine-game/{sessionId}/commands", sessionId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(JsonTestSupport.write(new EngineCommandRequest(key))))
                .andExpect(status().isOk());
    }
}
