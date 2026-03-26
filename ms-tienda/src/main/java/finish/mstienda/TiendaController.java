package finish.mstienda;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tienda")
public class TiendaController {

    @GetMapping
    public List<String> listar() {
        return List.of("Tienda Lima", "Tienda Miraflores", "Tienda San Isidro");
    }

    @GetMapping("/{id}")
    public String obtener(@PathVariable int id) {
        return "Tienda con id: " + id;
    }
}