package academy.devdojo.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
@AllArgsConstructor
public class Anime {
    private Long id;
    private String name;

    public static List<Anime> listAnimes(){
        List<Anime> animes = new ArrayList<>();
        animes.add(new Anime(1L, "Attack on Titan"));
        animes.add(new Anime(2L, "Kamui"));
        animes.add(new Anime(3L, "Naruto"));
        animes.add(new Anime(4L, "Kimetsu No Yaiba"));

        return  animes;
    }
}
