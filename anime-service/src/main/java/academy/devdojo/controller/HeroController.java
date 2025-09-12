package academy.devdojo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("v1/heroes")
public class HeroController {
    private static final List<String> HEROES = List.of("Guts","Zoro","Kakashi", "Goku");

    @GetMapping
    public List<String> listAllHeros(){
        return HEROES;
    }

    //Filtrar - receber o nome de um heroi
    @GetMapping("filter")
    public List<String> listAllHerosParam(@RequestParam(required = false) String name){
        return HEROES.stream().filter(hero -> hero.equalsIgnoreCase(name)).toList();
    }

    //Listra de parametros
    @GetMapping("filterList")
    public List<String> listAllHerosParamList(@RequestParam(defaultValue = "") List<String> names){
        return HEROES.stream().filter(names::contains).toList();
    }
}
