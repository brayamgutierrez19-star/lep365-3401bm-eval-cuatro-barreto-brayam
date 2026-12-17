package co.edu.iutepal.biblioteca_api.dto;

public class MaterialDTO {
    private Long id;
    private String codigo;
    private String titulo;
    private String tipo;
    private int año;
    private int paginas;
    private String autor; // Opcional para libros
    private String isbn; // Opcional para libros
    private boolean disponible;

    public MaterialDTO() {
    }

    public MaterialDTO(Long id, String codigo, String titulo, String tipo, int año, int paginas, boolean disponible, String autor, String isbn) {
        this.id = id;
        this.codigo = codigo;
        this.titulo = titulo;
        this.tipo = tipo;
        this.año = año;
        this.paginas = paginas;
        this.disponible = disponible;
        this.autor = autor;
        this.isbn = isbn;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getAño() { return año; }
    public void setAño(int año) { this.año = año; }

    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) { this.paginas = paginas; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}