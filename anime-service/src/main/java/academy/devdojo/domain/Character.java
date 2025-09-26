package academy.devdojo.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
public class Character {
    private Long id;
    private String name;
    private String animeName;
    private static List<Character> characters = new ArrayList<>();

    static {
        var light = builder().id(1L).name("Light Yagami").animeName("Death Note").build();
        var monkey = builder().id(2L).name("Monkey D. Luffy").animeName("One Piece").build();
        var goku = builder().id(3L).name("Son Goku").animeName("Dragon Ball").build();
        var tanjiro = builder().id(4L).name("Tanjiro Kamado").animeName("Kimetsu no Yaiba").build();

        characters.addAll(List.of(light, monkey, goku, tanjiro));
    }

    public static List<Character> getCharacters() {
        return characters;
    }
}
