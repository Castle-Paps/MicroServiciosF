package finish.msproductos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    public DataLoader(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }
    @Override
    public void run(String... args) throws Exception {
        // Tienda 1 - GameStore Lima
        productoRepository.save(new Producto("Control PS5", "Accesorios", 89.99, 50, 1L));
        productoRepository.save(new Producto("Teclado Gamer", "Perifericos", 49.99, 30, 1L));

        // Tienda 2 - GameStore Miraflores
        productoRepository.save(new Producto("Mouse RGB", "Perifericos", 29.99, 100, 2L));
        productoRepository.save(new Producto("Headset 7.1", "Audio", 69.99, 25, 2L));

        // Tienda 3 - GameStore San Isidro
        productoRepository.save(new Producto("Monitor 144Hz", "Pantallas", 299.99, 15, 3L));
        productoRepository.save(new Producto("Silla Gamer", "Muebles", 199.99, 10, 3L));

        // Tienda 4 - GameStore Surco
        productoRepository.save(new Producto("Webcam HD", "Perifericos", 59.99, 40, 4L));
        productoRepository.save(new Producto("Microfono USB", "Audio", 79.99, 20, 4L));
    }
}
