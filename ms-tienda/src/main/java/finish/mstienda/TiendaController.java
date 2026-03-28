package finish.mstienda;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/tienda")
public class TiendaController {

    private TiendaService tiendaService;
    private ProductoCliente productoCliente;

    public TiendaController (TiendaService tiendaService,ProductoCliente productoCliente) {
        this.tiendaService = tiendaService;
        this.productoCliente = productoCliente;
    }

    @GetMapping("/listado")
    public List<Tienda> findAll() {
        return tiendaService.listar();
    }

    @GetMapping("/sotienda/{id}")
    public ResponseEntity<Tienda> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(tiendaService.obtener(id));
    }

    @PostMapping("/agregar")
    public ResponseEntity<Tienda> guardar(@RequestBody Tienda tienda) {
        return ResponseEntity.ok(tiendaService.guardar(tienda));
    }

    @DeleteMapping("/borrar/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tiendaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/sotienda/{id}/productos")
    public ResponseEntity<TiendaResponse> detalle(@PathVariable Long id) {
        Tienda tienda = tiendaService.obtener(id);
        List<Producto> productos = productoCliente.obtenerProductosPorTienda(id);
        return ResponseEntity.ok(new TiendaResponse(tienda, productos));
    }
}