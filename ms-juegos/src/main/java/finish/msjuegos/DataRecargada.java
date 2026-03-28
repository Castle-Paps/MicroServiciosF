package finish.msjuegos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataRecargada implements CommandLineRunner {

    private JuegoRepository juegoRepository;

    public DataRecargada (JuegoRepository juegoRepository) {
        this.juegoRepository = juegoRepository;
    }


    @Override
    public void run(String... args) throws Exception {
        juegoRepository.save(new Juego("FIFA 25", "Deportes", 59.99, 100));
        juegoRepository.save(new Juego("Minecraft", "Sandbox", 29.99, 200));
        juegoRepository.save(new Juego("GTA V", "Accion", 19.99, 150));
        juegoRepository.save(new Juego("Elden Ring", "RPG", 49.99, 80));
    }
}
