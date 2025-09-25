package academy.devdojo.controller;


import academy.devdojo.domain.Studio;
import academy.devdojo.mapper.StudioMapper;
import academy.devdojo.request.StudioPostRequest;
import academy.devdojo.response.StudioGetResponse;
import academy.devdojo.response.StudioPostResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("v1/studios")
public class StudioController {
    private static final StudioMapper MAPPER = StudioMapper.INSTANCE;

    @GetMapping
    public ResponseEntity<List<StudioGetResponse>> filter(@RequestParam(required = false) String name) {
        log.debug("Request received to list all animes, param name '{}", name);

        var studios = Studio.getStudios();
        var studioGetResponsesList = MAPPER.toStudioGetResponseList(studios);
        if (name == null) return ResponseEntity.ok(studioGetResponsesList);

        var response = studioGetResponsesList.stream().filter(studio -> studio.getName().equalsIgnoreCase(name)).toList();

        return ResponseEntity.ok(response);


    }

    @GetMapping("{id}")
    public ResponseEntity<StudioGetResponse> filter(@PathVariable Long id) {
        log.debug("Request to find studio by id: {}", id);

        var studioGetResponse = Studio.getStudios().stream().filter(studio -> studio.getId().equals(id)).findFirst().map(MAPPER::toStudioGetResponse).orElse(null);

        return ResponseEntity.ok(studioGetResponse);

    }


    @PostMapping
    public ResponseEntity<StudioPostRequest> save(@RequestBody StudioPostRequest request) {
        log.debug("Request to save studio: {}", request);
        var studio = MAPPER.toStudio(request);

        Studio.getStudios().add(studio);

        var response = MAPPER.toStudioPostResponse(studio);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

}
