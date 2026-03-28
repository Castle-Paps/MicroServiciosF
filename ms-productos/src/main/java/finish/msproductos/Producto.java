package finish.msproductos;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Producto")
@Data
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
    private Long tiendaId;

    public Producto() {}

    public Producto(String nombre, String categoria, double precio, int stock, Long tiendaId) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.tiendaId = tiendaId;
    }


}
