package co.edu.iutepal.biblioteca_api.repositorio;

import co.edu.iutepal.biblioteca_api.modelo.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BibliotecaRepository extends JpaRepository<Material, Long> {
    List<Material> findByDisponibleTrue();
}