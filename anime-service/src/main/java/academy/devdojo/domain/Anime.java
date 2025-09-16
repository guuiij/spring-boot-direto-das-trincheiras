package academy.devdojo.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Anime {
    private Long id;
    private String name;
    // Lista de anime que é mutável
    private static List<Anime> animes = new ArrayList<>();
    static { // Inicializando lista
        animes.add(new Anime(1L, "Attack on Titan"));
        animes.add(new Anime(2L, "Kamui"));
        animes.add(new Anime(3L, "Naruto"));
        animes.add(new Anime(4L, "Kimetsu No Yaiba"));
    }

    public static List<Anime> getAnimes() {
        return animes;
    }

}
