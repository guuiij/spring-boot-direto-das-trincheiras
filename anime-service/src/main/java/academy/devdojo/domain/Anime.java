package academy.devdojo.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Anime {
    private Long id;
    private String name;
    private LocalDateTime createdAt;
    private static List<Anime> animes = new ArrayList<>();
    // Lista de anime que é mutável

    static { // Inicializando lista


        var attack = Anime.builder().id(1L).name( "Attack on Titan").createdAt(LocalDateTime.now()).build();
        var kamui = Anime.builder().id(2L).name( "Kamui").createdAt(LocalDateTime.now()).build();
        var naruto = Anime.builder().id(3L).name( "Naruto").createdAt(LocalDateTime.now()).build();
        var kimetsu = Anime.builder().id(4L).name( "Kimetsu No Yaiba").createdAt(LocalDateTime.now()).build();
        animes.addAll(List.of(attack, kamui, naruto, kimetsu));
    }

    public static List<Anime> getAnimes() {
        return animes;
    }

}
