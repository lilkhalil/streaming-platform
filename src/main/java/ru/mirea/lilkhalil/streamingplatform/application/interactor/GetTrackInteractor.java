package ru.mirea.lilkhalil.streamingplatform.application.interactor;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mirea.lilkhalil.streamingplatform.adapters.rest.dto.TrackDto;
import ru.mirea.lilkhalil.streamingplatform.application.port.in.GetTrackUseCase;
import ru.mirea.lilkhalil.streamingplatform.domain.exception.TrackNotFoundException;
import ru.mirea.lilkhalil.streamingplatform.application.port.out.TrackRepository;
import ru.mirea.lilkhalil.streamingplatform.application.mapper.TrackMapper;

@Service
@RequiredArgsConstructor
public class GetTrackInteractor implements GetTrackUseCase {

    private static final String MESSAGE = "Track with id [{}] not found";

    private final TrackRepository trackRepository;
    private final TrackMapper trackMapper;

    @Override
    public TrackDto execute(Long id) {
        return trackRepository.findById(id)
                .map(trackMapper::trackToTrackDto)
                .orElseThrow(() -> new TrackNotFoundException(MESSAGE, id));
    }
}
