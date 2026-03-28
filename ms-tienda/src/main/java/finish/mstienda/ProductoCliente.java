package finish.mstienda;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "ms-productos", url = "http://host.docker.internal:8083")
public interface ProductoCliente {

    @GetMapping("/productos/portienda/{tiendaId}")
    List<Producto> obtenerProductosPorTienda(@PathVariable Long tiendaId);
}
