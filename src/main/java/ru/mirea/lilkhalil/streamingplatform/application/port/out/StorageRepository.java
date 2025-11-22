package ru.mirea.lilkhalil.streamingplatform.application.port.out;

import org.springframework.core.io.Resource;

public interface StorageRepository {
    Resource getFile(String objectId);
}
