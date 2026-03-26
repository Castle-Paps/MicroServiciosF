package finish.msjuegos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/juegos")
public class JuegosController {

    @GetMapping
    public List<String> listar() {
        return List.of("FIFA 25", "Minecraft", "GTA V");
    }

    @GetMapping("/{id}")
    public String obtener(@PathVariable int id) {
        return "Juego con id: " + id;
    }
}