package game.backend;

import game.creatures.BedOfChaos;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OriginalGameLogicTest {
    @Test
    void bedOfChaosStartsWithNoAccumulatedComponentDamage() {
        BedOfChaos boss = new BedOfChaos("Bed of Chaos", 'T', 1000, false);

        assertThat(boss.calculateAccumulatedDamage()).isZero();
    }
}
