package academy.devdojo.controller;


import academy.devdojo.domain.Character;
import academy.devdojo.mapper.CharacterMapper;
import academy.devdojo.request.CharacterPostRequest;
import academy.devdojo.response.CharacterGetResponse;
import academy.devdojo.response.CharacterPostResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("v1/characters")
public class CharacterController {
    private static final CharacterMapper MAPPER = CharacterMapper.INSTANCE;

    @GetMapping
    public ResponseEntity<List<CharacterGetResponse>> listAll(@RequestParam(required = false) String name) {
        log.debug("Request received to list all characters, param name: {}", name);

        var characters = Character.getCharacters();
        var characterGetResponseList = MAPPER.toCharacterGetResponseList(characters);
        if (name == null) return ResponseEntity.ok(characterGetResponseList);

        var response = characterGetResponseList.stream().filter(character -> character.getName().equalsIgnoreCase(name)).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<CharacterGetResponse> filterById(@PathVariable Long id) {
        log.debug("Request to find character by id: {}", id);

        var characterGetResponse = Character.getCharacters().stream().filter(character -> character.getId().equals(id)).findFirst().map(MAPPER::toCharacterGetResponse).orElse(null);

        return ResponseEntity.ok(characterGetResponse);
    }

    @PostMapping
    public ResponseEntity<CharacterPostResponse> save(@RequestBody CharacterPostRequest request) {
        log.debug("Request to save character: {}", request);
        var character = MAPPER.toCharacter(request);

        Character.getCharacters().add(character);

        var response = MAPPER.toCharacterPostResponse(character);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

}
