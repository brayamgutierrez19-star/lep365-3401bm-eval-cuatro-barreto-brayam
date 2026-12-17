package co.edu.iutepal.biblioteca_api.repositorio;

import co.edu.iutepal.biblioteca_api.modelo.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {
    Optional<Material> findByCodigo(String codigo);
}