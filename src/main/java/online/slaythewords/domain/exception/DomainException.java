package online.slaythewords.domain.exception;

import lombok.Getter;

@Getter
public abstract class DomainException extends RuntimeException {
    private final ErrorCode errorCode;
    private final Object[] args;

    protected DomainException(ErrorCode errorCode, Object... args){
        super(errorCode.getCode());
        this.errorCode = errorCode;
        this.args = args;
    }
}
