package finish.msproductos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductosController {

    @GetMapping
    public List<String> listar() {
        return List.of("Laptop", "Mouse", "Teclado");
    }

    @GetMapping("/{id}")
    public String obtener(@PathVariable int id) {
        return "Producto con id: " + id;
    }
}