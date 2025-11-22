package ru.mirea.lilkhalil.streamingplatform.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.mirea.lilkhalil.streamingplatform.adapters.rest.dto.TrackDto;
import ru.mirea.lilkhalil.streamingplatform.domain.entity.Track;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TrackMapper {
    TrackDto trackToTrackDto(Track track);
}
