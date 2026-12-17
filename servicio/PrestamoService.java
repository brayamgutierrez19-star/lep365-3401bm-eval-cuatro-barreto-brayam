package co.edu.iutepal.biblioteca_api.servicio;

import co.edu.iutepal.biblioteca_api.dto.PrestamoRequest;
import co.edu.iutepal.biblioteca_api.modelo.Material;
import co.edu.iutepal.biblioteca_api.modelo.Prestamo;
import co.edu.iutepal.biblioteca_api.repositorio.MaterialRepository;
import co.edu.iutepal.biblioteca_api.repositorio.PrestamoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final MaterialRepository materialRepository;

    public PrestamoService(PrestamoRepository prestamoRepository, MaterialRepository materialRepository) {
        this.prestamoRepository = prestamoRepository;
        this.materialRepository = materialRepository;
    }

    public List<Prestamo> listarTodos() {
        return prestamoRepository.findAll();
    }

    @Transactional
    public Prestamo registrarPrestamo(PrestamoRequest request) {
        Material material = materialRepository.findById(request.getMaterialId())
                .orElseThrow(() -> new RuntimeException("Material no encontrado"));

        if (!material.isDisponible()) {
            throw new RuntimeException("El material ya está prestado");
        }

        material.setDisponible(false);
        materialRepository.save(material);

        Prestamo prestamo = new Prestamo();
        prestamo.setMaterial(material);
        prestamo.setUsuario(request.getUsuario());
        prestamo.setFechaPrestamo(request.getFechaPrestamo() != null ? request.getFechaPrestamo() : LocalDate.now());
        prestamo.setFechaDevolucion(request.getFechaDevolucion());
        prestamo.setDevuelto(false);

        return prestamoRepository.save(prestamo);
    }

    @Transactional
    public Prestamo registrarDevolucion(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamo.setDevuelto(true);
        prestamo.setFechaDevolucion(LocalDate.now());

        Material material = prestamo.getMaterial();
        material.setDisponible(true);
        materialRepository.save(material);

        return prestamoRepository.save(prestamo);
    }
}