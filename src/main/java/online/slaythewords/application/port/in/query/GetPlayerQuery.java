package online.slaythewords.application.port.in.query;

import java.util.UUID;

public interface GetPlayerQuery {
    PlayerDetailsView getPlayerById(UUID id);
}
