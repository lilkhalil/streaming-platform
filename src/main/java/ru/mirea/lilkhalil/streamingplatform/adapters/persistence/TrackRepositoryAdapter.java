package ru.mirea.lilkhalil.streamingplatform.adapters.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.mirea.lilkhalil.streamingplatform.domain.entity.Track;
import ru.mirea.lilkhalil.streamingplatform.application.port.out.TrackRepository;
import ru.mirea.lilkhalil.streamingplatform.adapters.persistence.jpa.TrackJpaRepository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class TrackRepositoryAdapter implements TrackRepository {

    private final TrackJpaRepository trackJpaRepository;

    @Override
    public Optional<Track> findById(Long id) {
        return trackJpaRepository.findById(id);
    }

    @Override
    public List<Track> findAll() {
        return trackJpaRepository.findAll();
    }
}
