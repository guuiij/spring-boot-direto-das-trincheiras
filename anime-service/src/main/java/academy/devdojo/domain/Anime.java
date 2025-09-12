package academy.devdojo.domain;

import java.util.ArrayList;
import java.util.List;


public class Anime {
    private Long id;
    private String name;

    public Anime(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static List<Anime> listAnimes(){
        List<Anime> animes = new ArrayList<>();
        animes.add(new Anime(1L, "Attack on Titan"));
        animes.add(new Anime(2L, "Kamui"));
        animes.add(new Anime(3L, "Naruto"));
        animes.add(new Anime(4L, "Kimetsu No Yaiba"));

        return  animes;
    }
}
