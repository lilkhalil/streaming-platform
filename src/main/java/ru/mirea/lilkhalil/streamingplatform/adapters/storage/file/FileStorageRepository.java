package ru.mirea.lilkhalil.streamingplatform.adapters.storage.file;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import ru.mirea.lilkhalil.streamingplatform.application.port.out.StorageRepository;

@Service
@RequiredArgsConstructor
public class FileStorageRepository implements StorageRepository {

    private static final String CLASSPATH_URL_TEMPLATE = "classpath:%s.mp3";

    private final ResourceLoader resourceLoader;

    @Override
    public Resource getFile(String objectId) {
        return resourceLoader.getResource(CLASSPATH_URL_TEMPLATE.formatted(objectId));
    }
}
