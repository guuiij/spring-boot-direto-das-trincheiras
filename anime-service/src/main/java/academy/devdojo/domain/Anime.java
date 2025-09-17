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
    private static List<Anime> animes = new ArrayList<>();
    // Lista de anime que é mutável

    static { // Inicializando lista
        var attack = new Anime(1L, "Attack on Titan");
        var kamui = new Anime(2L, "Kamui");
        var naruto = new Anime(3L, "Naruto");
        var kimetsu = new Anime(4L, "Kimetsu No Yaiba");
        animes.addAll(List.of(attack, kamui, naruto, kimetsu));
    }

    public static List<Anime> getAnimes() {
        return animes;
    }

}
