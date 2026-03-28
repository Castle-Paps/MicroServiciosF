package finish.msjuegos;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Juego")
@Data
public class Juego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String genero;
    private Double precio;
    private Integer stock;


    public Juego() {

    }

    public Juego(String nombre, String genero, Double precio, Integer stock) {
        this.nombre = nombre;
        this.genero = genero;
        this.precio = precio;
        this.stock = stock;
    }


}
