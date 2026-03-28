package finish.msjuegos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JuegoService {


    private JuegoRepository juegoRepository;

    public JuegoService(JuegoRepository juegoRepository) {
        this.juegoRepository = juegoRepository;
    }

    public List<Juego> findAll() {
        return juegoRepository.findAll();
    }

    public Juego obtener (Long id) {
        return juegoRepository.findById(id).orElseThrow(() -> new RuntimeException(
                "No existe el juego con la id :"+id));
    }

    public Juego guardar(Juego juego) {
        return juegoRepository.save(juego);
    }

    public void Eliminar (Long id) {
        juegoRepository.deleteById(id);
    }
}
