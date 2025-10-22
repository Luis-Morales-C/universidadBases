package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class TituloUniversitario {
    private final IntegerProperty id_titulo;
    private final IntegerProperty id_profesor;
    private final IntegerProperty id_nivel_educativo;
    private final StringProperty institucion;
    private final StringProperty titulo_obtenido;
    private final ObjectProperty<LocalDate> fecha_obtencion;
    private final StringProperty pais;

    public TituloUniversitario() {
        this.id_titulo = new SimpleIntegerProperty();
        this.id_profesor = new SimpleIntegerProperty();
        this.id_nivel_educativo = new SimpleIntegerProperty();
        this.institucion = new SimpleStringProperty();
        this.titulo_obtenido = new SimpleStringProperty();
        this.fecha_obtencion = new SimpleObjectProperty<>();
        this.pais = new SimpleStringProperty();
    }

    public int getId_titulo() { return id_titulo.get(); }
    public void setId_titulo(int id_titulo) { this.id_titulo.set(id_titulo); }
    public IntegerProperty id_tituloProperty() { return id_titulo; }

    public int getId_profesor() { return id_profesor.get(); }
    public void setId_profesor(int id_profesor) { this.id_profesor.set(id_profesor); }
    public IntegerProperty id_profesorProperty() { return id_profesor; }

    public int getId_nivel_educativo() { return id_nivel_educativo.get(); }
    public void setId_nivel_educativo(int id_nivel_educativo) { this.id_nivel_educativo.set(id_nivel_educativo); }
    public IntegerProperty id_nivel_educativoProperty() { return id_nivel_educativo; }

    public String getInstitucion() { return institucion.get(); }
    public void setInstitucion(String institucion) { this.institucion.set(institucion); }
    public StringProperty institucionProperty() { return institucion; }

    public String getTitulo_obtenido() { return titulo_obtenido.get(); }
    public void setTitulo_obtenido(String titulo_obtenido) { this.titulo_obtenido.set(titulo_obtenido); }
    public StringProperty titulo_obtenidoProperty() { return titulo_obtenido; }

    public LocalDate getFecha_obtencion() { return fecha_obtencion.get(); }
    public void setFecha_obtencion(LocalDate fecha_obtencion) { this.fecha_obtencion.set(fecha_obtencion); }
    public ObjectProperty<LocalDate> fecha_obtencionProperty() { return fecha_obtencion; }

    public String getPais() { return pais.get(); }
    public void setPais(String pais) { this.pais.set(pais); }
    public StringProperty paisProperty() { return pais; }
}
