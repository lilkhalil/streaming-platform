package ru.mirea.lilkhalil.streamingplatform.adapters.rest;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.mirea.lilkhalil.streamingplatform.application.port.in.StreamTrackUseCase;

@Service
@RequiredArgsConstructor
public class StreamApiDelegateImpl implements StreamApiDelegate {

    private final StreamTrackUseCase streamTrackUseCase;

    @Override
    public ResponseEntity<@NonNull Resource> streamTrack(String objectId) {
        return ResponseEntity.status(HttpStatus.OK)
                .contentType(MediaType.valueOf("audio/mpeg"))
                .body(streamTrackUseCase.execute(objectId));
    }
}
