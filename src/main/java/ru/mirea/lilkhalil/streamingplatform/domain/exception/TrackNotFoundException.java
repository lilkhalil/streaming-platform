package ru.mirea.lilkhalil.streamingplatform.domain.exception;

import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MessageFormatter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class TrackNotFoundException extends RuntimeException {

    public TrackNotFoundException(FormattingTuple tuple) {
        super(tuple.getMessage(), tuple.getThrowable());
    }

    public TrackNotFoundException(String pattern, Object ... args) {
        this(MessageFormatter.arrayFormat(pattern, args));
    }
}
