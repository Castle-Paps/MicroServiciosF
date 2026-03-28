package finish.msjuegos;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/juegos")
public class JuegosController {


    private final JuegoService juegoService;

    public JuegosController(JuegoService juegoService) {
        this.juegoService = juegoService;
    }

    @GetMapping("/listado")
    public List<Juego> findAll() {
        return juegoService.findAll();
    }

    @GetMapping("/solojuego/{id}")
    public ResponseEntity<Juego> obtener (@PathVariable Long id) {
        return ResponseEntity.ok(juegoService.obtener(id));
    }

    @PostMapping("/agregar")
    public ResponseEntity<Juego> guadar(@RequestBody Juego juego) {
        return ResponseEntity.ok(juegoService.guardar(juego));
    }

    @DeleteMapping("/borrar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        juegoService.Eliminar(id);
        return ResponseEntity.noContent().build();
    }
}