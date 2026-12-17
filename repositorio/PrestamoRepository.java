package co.edu.iutepal.biblioteca_api.repositorio;

import co.edu.iutepal.biblioteca_api.modelo.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findByDevueltoFalse();
}