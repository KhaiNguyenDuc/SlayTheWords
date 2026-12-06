package online.slaythewords.domain.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ErrorCode {
    PLAYER_NOT_FOUND("error.player.not-found");

    private final String code;

}
