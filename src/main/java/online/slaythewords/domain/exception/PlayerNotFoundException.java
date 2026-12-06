package online.slaythewords.domain.exception;

public class PlayerNotFoundException extends DomainException {

    public PlayerNotFoundException(Object... args) {
        super(ErrorCode.PLAYER_NOT_FOUND, args);
    }
}