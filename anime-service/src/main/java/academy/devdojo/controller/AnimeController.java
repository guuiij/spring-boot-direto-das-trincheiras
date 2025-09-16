package academy.devdojo.controller;


import academy.devdojo.domain.Anime;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@RestController()
@RequestMapping("v1/animes")
public class AnimeController {

    @GetMapping()
    public List<Anime> filter(@RequestParam(required = false) String name) {
        var animes = Anime.getAnimes();
        if (name == null) return animes;

        return animes.stream()
                .filter(anime -> anime.getName().equalsIgnoreCase(name))
                .toList();
    }

    @GetMapping("{id}")
    public Anime findById(@PathVariable Long id) {
        return Anime.getAnimes()
                .stream()
                .filter(anime -> anime.getId().equals(id))
                .findFirst().orElse(null);
    }

    @PostMapping
    public Anime save(@RequestBody Anime animeRequest) {                ;

        if (animeRequest.getId() != null) {
            System.out.printf("ID ignorado...");
        }

        animeRequest.setId(ThreadLocalRandom.current().nextLong(1, 1000));
        Anime.getAnimes().add(animeRequest);

        return animeRequest;

    }

}
