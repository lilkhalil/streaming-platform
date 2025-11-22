package ru.mirea.lilkhalil.streamingplatform.adapters.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mirea.lilkhalil.streamingplatform.domain.entity.Track;

public interface TrackJpaRepository extends JpaRepository<Track, Long> {
}
