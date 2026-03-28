package finish.mstienda;


import lombok.Data;
import lombok.Getter;

import java.util.List;

@Getter
public class TiendaResponse {

    private Tienda tienda;
    private List<Producto> productos;

    public TiendaResponse(Tienda tienda, List<Producto> productos) {
        this.tienda = tienda;
        this.productos = productos;
    }

}
