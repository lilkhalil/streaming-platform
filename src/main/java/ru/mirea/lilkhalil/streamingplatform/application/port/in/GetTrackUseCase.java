package ru.mirea.lilkhalil.streamingplatform.application.port.in;

import ru.mirea.lilkhalil.streamingplatform.adapters.rest.dto.TrackDto;

public interface GetTrackUseCase {
    TrackDto execute(Long id);
}
