package academy.devdojo.response;

import lombok.Getter;
import lombok.Setter;

import java.time.Year;

@Getter
@Setter
public class StudioPostResponse {
    private Long id;
    private String name;
    private Year foundedYear;
}
