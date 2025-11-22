package ru.mirea.lilkhalil.streamingplatform.application.interactor;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mirea.lilkhalil.streamingplatform.adapters.rest.dto.TrackDto;
import ru.mirea.lilkhalil.streamingplatform.application.port.in.ListTracksUseCase;
import ru.mirea.lilkhalil.streamingplatform.application.port.out.TrackRepository;
import ru.mirea.lilkhalil.streamingplatform.application.mapper.TrackMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListTracksInteractor implements ListTracksUseCase {

    private final TrackRepository trackRepository;
    private final TrackMapper trackMapper;

    public List<TrackDto> execute() {
        return trackRepository.findAll().stream()
                .map(trackMapper::trackToTrackDto)
                .toList();
    }

}
