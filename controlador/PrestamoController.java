package co.edu.iutepal.biblioteca_api.controlador;

import co.edu.iutepal.biblioteca_api.dto.PrestamoRequest;
import co.edu.iutepal.biblioteca_api.dto.PrestamoResponse;
import co.edu.iutepal.biblioteca_api.modelo.Prestamo;
import co.edu.iutepal.biblioteca_api.servicio.PrestamoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping
    public ResponseEntity<List<PrestamoResponse>> listar() {
        return ResponseEntity.ok(prestamoService.listarTodos().stream().map(this::toResponse).collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<PrestamoResponse> registrar(@RequestBody PrestamoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(prestamoService.registrarPrestamo(request)));
    }

    @PutMapping("/{id}/devolver")
    public ResponseEntity<PrestamoResponse> devolver(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(prestamoService.registrarDevolucion(id)));
    }

    private PrestamoResponse toResponse(Prestamo p) {
        return new PrestamoResponse(
                p.getId(),
                p.getMaterial().getCodigo(),
                p.getMaterial().getTitulo(),
                p.getUsuario(),
                p.getFechaPrestamo(),
                p.getFechaDevolucion(),
                p.isDevuelto()
        );
    }
}