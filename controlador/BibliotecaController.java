package co.edu.iutepal.biblioteca_api.controlador;

import co.edu.iutepal.biblioteca_api.dto.MaterialDTO;
import co.edu.iutepal.biblioteca_api.servicio.BibliotecaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/biblioteca")
public class BibliotecaController {

    private final BibliotecaService bibliotecaService;

    public BibliotecaController(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<MaterialDTO>> listarDisponibles() {
        return ResponseEntity.ok(bibliotecaService.listarDisponibles().stream().map(m -> new MaterialDTO(
                m.getId(), m.getCodigo(), m.getTitulo(), m.getTipo(), m.getAño(), m.getPaginas(), m.isDisponible(), null, null
        )).collect(Collectors.toList()));
    }
}