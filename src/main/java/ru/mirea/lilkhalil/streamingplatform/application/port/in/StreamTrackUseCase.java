package ru.mirea.lilkhalil.streamingplatform.application.port.in;

import org.springframework.core.io.Resource;

public interface StreamTrackUseCase {
    Resource execute(String objectId);
}
