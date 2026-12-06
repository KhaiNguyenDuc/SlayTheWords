package online.slaythewords.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import online.slaythewords.application.port.out.PlayerPersistencePort;
import online.slaythewords.domain.model.Players;
import online.slaythewords.infrastructure.adapter.out.entity.PlayerEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PlayerJpaAdapter implements PlayerPersistencePort {

    private final PlayerJpaRepository playerJpaRepository;

    public Optional<Players> findPlayerById(UUID id){
        return playerJpaRepository.findById(id)
                .map(this::toDomain);

    }

    private Players toDomain(PlayerEntity playerEntity){
        Players players = new Players();
        players.setId(playerEntity.getId());
        players.setName(playerEntity.getName());
        return players;
    }

}
