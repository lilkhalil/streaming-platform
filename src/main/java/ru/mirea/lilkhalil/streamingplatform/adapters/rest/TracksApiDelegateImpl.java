package ru.mirea.lilkhalil.streamingplatform.adapters.rest;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.mirea.lilkhalil.streamingplatform.adapters.rest.dto.TrackDto;
import ru.mirea.lilkhalil.streamingplatform.application.port.in.GetTrackUseCase;
import ru.mirea.lilkhalil.streamingplatform.application.port.in.ListTracksUseCase;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TracksApiDelegateImpl implements TracksApiDelegate {

    private final GetTrackUseCase getTrackUseCase;
    private final ListTracksUseCase listTracksUseCase;

    @Override
    public ResponseEntity<@NonNull List<TrackDto>> getAllTracks() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(listTracksUseCase.execute());
    }

    @Override
    public ResponseEntity<@NonNull TrackDto> getTrackById(Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(getTrackUseCase.execute(id));
    }
}
