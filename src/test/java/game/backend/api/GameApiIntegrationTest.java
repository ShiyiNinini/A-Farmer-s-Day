package game.backend.api;

import game.backend.FarmersDayApiApplication;
import game.backend.domain.CropType;
import game.backend.dto.GameStateDto;
import game.backend.dto.HarvestRequest;
import game.backend.dto.PlantRequest;
import game.backend.dto.PurchaseRequest;
import game.backend.dto.WaterRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = FarmersDayApiApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class GameApiIntegrationTest {
    @Autowired
    private TestRestTemplate rest;

    @Test
    void createFetchAndRunFarmingFlowThroughHttp() {
        GameStateDto created = rest.postForObject("/games", null, GameStateDto.class);

        rest.postForObject("/games/" + created.gameId() + "/actions/purchase", new PurchaseRequest("Kale", "Watering Can"), Object.class);
        rest.postForObject("/games/" + created.gameId() + "/actions/purchase", new PurchaseRequest("Sellen", "Axe"), Object.class);
        rest.postForObject("/games/" + created.gameId() + "/actions/plant", new PlantRequest(CropType.APPLE, 1, 1), Object.class);
        rest.postForObject("/games/" + created.gameId() + "/actions/water", new WaterRequest(1, 1), Object.class);
        rest.postForObject("/games/" + created.gameId() + "/actions/water", new WaterRequest(1, 1), Object.class);
        rest.postForObject("/games/" + created.gameId() + "/actions/harvest", new HarvestRequest(1, 1), Object.class);
        GameStateDto state = rest.getForObject("/games/" + created.gameId(), GameStateDto.class);

        assertThat(state.inventory()).containsEntry("Apple", 1);
    }

    @Test
    void invalidGameIdReturnsNotFound() {
        ResponseEntity<String> response = rest.getForEntity("/games/missing-save", String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).contains("Game save not found");
    }
}
