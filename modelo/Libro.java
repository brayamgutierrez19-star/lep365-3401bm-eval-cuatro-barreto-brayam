package co.edu.iutepal.biblioteca_api.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "libros")
@PrimaryKeyJoinColumn(name = "id")
public class Libro extends Material {

    private String autor;
    private String isbn;

    public Libro() {
    }

    public Libro(Long id, String codigo, String titulo, String tipo, int año, int paginas, boolean disponible, String autor, String isbn) {
        super(id, codigo, titulo, tipo, año, paginas, disponible);
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}