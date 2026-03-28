package finish.mstienda;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private TiendaRepository tiendaRepository;

    public DataLoader(TiendaRepository tiendaRepository) {
        this.tiendaRepository = tiendaRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        tiendaRepository.save(new Tienda("GameStore Lima", "Av. Larco 123", "Lima", "01-2345678"));
        tiendaRepository.save(new Tienda("GameStore Miraflores", "Av. Benavides 456", "Miraflores", "01-3456789"));
        tiendaRepository.save(new Tienda("GameStore San Isidro", "Calle Las Flores 789", "San Isidro", "01-4567890"));
        tiendaRepository.save(new Tienda("GameStore Surco", "Av. Primavera 321", "Surco", "01-5678901"));

    }
}
