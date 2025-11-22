package ru.mirea.lilkhalil.streamingplatform.application.interactor;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import ru.mirea.lilkhalil.streamingplatform.application.port.in.StreamTrackUseCase;
import ru.mirea.lilkhalil.streamingplatform.application.port.out.StorageRepository;

@Service
@RequiredArgsConstructor
public class StreamTrackInteractor implements StreamTrackUseCase {

    private final StorageRepository storageRepository;

    public Resource execute(String objectId) {
        return storageRepository.getFile(objectId);
    }
}
