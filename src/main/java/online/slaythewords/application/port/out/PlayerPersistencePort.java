package online.slaythewords.application.port.out;

import online.slaythewords.domain.model.Players;

import java.util.Optional;
import java.util.UUID;

public interface PlayerPersistencePort {
    Optional<Players> findPlayerById(UUID id);
}
