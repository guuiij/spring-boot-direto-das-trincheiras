package academy.devdojo.mapper;

import academy.devdojo.domain.Studio;
import academy.devdojo.request.StudioPostRequest;
import academy.devdojo.response.StudioGetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface StudioMapper {
    StudioMapper INSTANCE = Mappers.getMapper(StudioMapper.class);

    @Mapping(target = "foundedYear", expression = "java(java.time.Year.now())")
    @Mapping(target = "id",expression = "java(java.util.concurrent.ThreadLocalRandom.current().nextLong(100_000))")
    Studio toStudio(StudioPostRequest request);

    StudioPostRequest toStudioPostResponse(Studio studio);

    StudioGetResponse toStudioGetResponse(Studio studio);

    List<StudioGetResponse> toStudioGetResponseList(List<Studio> studios);

}
