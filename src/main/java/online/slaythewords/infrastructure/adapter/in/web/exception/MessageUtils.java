package online.slaythewords.infrastructure.adapter.in.web.exception;

import lombok.RequiredArgsConstructor;
import online.slaythewords.domain.exception.ErrorCode;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MessageUtils {

    private final MessageSource messageSource;

    public String getMessage(String code, Object... args) {
        return messageSource.getMessage(
                code,
                args,
                code,
                LocaleContextHolder.getLocale()
        );
    }

    public String getMessage(ErrorCode errorCode, Object... args) {
        return getMessage(errorCode.getCode(), args);
    }
}