package co.edu.iutepal.biblioteca_api.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "materiales")
@Inheritance(strategy = InheritanceType.JOINED)
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private int año;

    @Column(nullable = false)
    private int paginas;

    private boolean disponible = true;

    public Material() {
    }

    public Material(Long id, String codigo, String titulo, String tipo, int año, int paginas, boolean disponible) {
        this.id = id;
        this.codigo = codigo;
        this.titulo = titulo;
        this.tipo = tipo;
        this.año = año;
        this.paginas = paginas;
        this.disponible = disponible;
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
}