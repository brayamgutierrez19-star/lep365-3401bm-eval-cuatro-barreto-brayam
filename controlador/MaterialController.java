package co.edu.iutepal.biblioteca_api.controlador;

import co.edu.iutepal.biblioteca_api.dto.MaterialDTO;
import co.edu.iutepal.biblioteca_api.modelo.Libro;
import co.edu.iutepal.biblioteca_api.modelo.Material;
import co.edu.iutepal.biblioteca_api.servicio.MaterialService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping
    public ResponseEntity<List<MaterialDTO>> listar() {
        return ResponseEntity.ok(materialService.listarTodos().stream().map(this::toDTO).collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<MaterialDTO> crear(@RequestBody MaterialDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(toDTO(materialService.crearMaterial(dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        materialService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private MaterialDTO toDTO(Material m) {
        String autor = (m instanceof Libro) ? ((Libro) m).getAutor() : null;
        String isbn = (m instanceof Libro) ? ((Libro) m).getIsbn() : null;
        return new MaterialDTO(m.getId(), m.getCodigo(), m.getTitulo(), m.getTipo(), m.getAño(), m.getPaginas(), m.isDisponible(), autor, isbn);
    }
}