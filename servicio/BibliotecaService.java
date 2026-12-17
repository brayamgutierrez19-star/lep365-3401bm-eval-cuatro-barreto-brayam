package co.edu.iutepal.biblioteca_api.servicio;

import co.edu.iutepal.biblioteca_api.modelo.Material;
import co.edu.iutepal.biblioteca_api.repositorio.BibliotecaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository) {
        this.bibliotecaRepository = bibliotecaRepository;
    }

    public List<Material> listarDisponibles() {
        return bibliotecaRepository.findByDisponibleTrue();
    }
}