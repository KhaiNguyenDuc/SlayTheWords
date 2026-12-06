package online.slaythewords.application.service;

import lombok.RequiredArgsConstructor;
import online.slaythewords.application.port.in.query.GetPlayerQuery;
import online.slaythewords.application.port.in.query.PlayerDetailsView;
import online.slaythewords.application.port.out.PlayerPersistencePort;
import online.slaythewords.domain.exception.PlayerNotFoundException;
import online.slaythewords.domain.model.Players;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GetPlayerService implements GetPlayerQuery {

    private final PlayerPersistencePort playerPersistencePort;
    public static final String NOT_FOUND_ERROR_CODE = "error.player.not-found";

    @Override
    public PlayerDetailsView getPlayerById(UUID id) {
        return playerPersistencePort.findPlayerById(id)
                .map(this::toDetailsView)
                .orElseThrow(() -> new PlayerNotFoundException(id));
    }

    private PlayerDetailsView toDetailsView(Players player) {
        return new PlayerDetailsView(
                player.getId(),
                player.getName()
        );
    }
}
