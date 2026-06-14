package game.backend.repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "game_saves")
public class JpaGameSaveEntity {
    @Id
    private String gameId;

    @Lob
    @Column(nullable = false)
    private String payload;

    protected JpaGameSaveEntity() {
    }

    public JpaGameSaveEntity(String gameId, String payload) {
        this.gameId = gameId;
        this.payload = payload;
    }

    public String getGameId() {
        return gameId;
    }

    public String getPayload() {
        return payload;
    }
}
