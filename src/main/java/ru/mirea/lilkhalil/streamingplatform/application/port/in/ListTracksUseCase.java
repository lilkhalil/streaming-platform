package ru.mirea.lilkhalil.streamingplatform.application.port.in;

import ru.mirea.lilkhalil.streamingplatform.adapters.rest.dto.TrackDto;

import java.util.List;

public interface ListTracksUseCase {
    List<TrackDto> execute();
}
