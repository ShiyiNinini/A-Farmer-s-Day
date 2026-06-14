package game.backend.save;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameSaveRepository extends JpaRepository<GameSave, Long> {
    List<GameSave> findAllByOrderByUpdatedAtDesc();
}
