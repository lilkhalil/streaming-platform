package ru.mirea.lilkhalil.streamingplatform.application.port.out;

import ru.mirea.lilkhalil.streamingplatform.domain.entity.Track;

import java.util.List;
import java.util.Optional;

public interface TrackRepository {
    Optional<Track> findById(Long id);
    List<Track> findAll();
}
