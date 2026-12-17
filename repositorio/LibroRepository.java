package co.edu.iutepal.biblioteca_api.repositorio;

import co.edu.iutepal.biblioteca_api.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}