package finish.mstienda;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TiendaService {

    private final TiendaRepository tiendaRepository;

    public TiendaService(TiendaRepository tiendaRepository) {
        this.tiendaRepository = tiendaRepository;
    }

    public List<Tienda> listar() {
        return tiendaRepository.findAll();
    }

    public Tienda obtener(Long id) {
        return tiendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tienda no encontrada"));
    }

    public Tienda guardar(Tienda tienda) {
        return tiendaRepository.save(tienda);
    }

    public void eliminar(Long id) {
        tiendaRepository.deleteById(id);
    }
}
