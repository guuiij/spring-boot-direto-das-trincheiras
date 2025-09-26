package academy.devdojo.mapper;

import academy.devdojo.domain.Character;
import academy.devdojo.request.CharacterPostRequest;
import academy.devdojo.response.CharacterGetResponse;
import academy.devdojo.response.CharacterPostResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface CharacterMapper {
    CharacterMapper INSTANCE = Mappers.getMapper(CharacterMapper.class);

    @Mapping(target = "id", expression = "java(java.util.concurrent.ThreadLocalRandom.current().nextLong(100_000))")
    Character toCharacter(CharacterPostRequest postRequest);

    CharacterPostResponse toCharacterPostResponse(Character character);

    CharacterGetResponse toCharacterGetResponse(Character character);

    List<CharacterGetResponse> toCharacterGetResponseList(List<Character> characters);

}
