package game.backend;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

class WebUiStaticAssetTest {
    @Test
    void playableHomePageIsAvailableAsStaticAsset() throws Exception {
        String html = Files.readString(Path.of("src/main/resources/static/index.html"));

        assertThat(html).contains("A Farmer's Day");
        assertThat(html).contains("New Game");
        assertThat(html).contains("farm-grid");
        assertThat(html).doesNotContain("JUnit");
    }
}
