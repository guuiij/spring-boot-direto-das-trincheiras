package academy.devdojo.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
public class Studio {
    private Long id;
    private String name;
    private Year foundedYear;
    private static List<Studio> studios = new ArrayList<>();


    static {
        var abbey = builder().id(1L).name("Abbey Road Studios").foundedYear(Year.of(1931)).build();
        var sun = builder().id(2L).name("Sun Studio").foundedYear(Year.of(1950)).build();
        var hitsvile = builder().id(3L).name("Hitsville U.S.A. (Motown Studio A)").foundedYear(Year.of(1959)).build();
        var muscle = builder().id(4L).name("Muscle Shoals Sound Studio").foundedYear(Year.of(1969)).build();

        studios.addAll(List.of(abbey, sun, hitsvile, muscle));
    }

    public static List<Studio> getStudios() {
        return studios;
    }
}
