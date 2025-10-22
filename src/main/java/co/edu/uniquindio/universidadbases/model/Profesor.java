package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;
import java.time.LocalDate;

public class Profesor {
    private final IntegerProperty id_profesor;
    private final StringProperty documento_identidad;
    private final IntegerProperty id_tipo_documento;
    private final StringProperty nombres;
    private final StringProperty apellidos;
    private final StringProperty email_institucional;
    private final StringProperty telefono;
    private final ObjectProperty<LocalDate> fecha_vinculacion;
    private final IntegerProperty horas_minimas;
    private final IntegerProperty horas_maximas;
    private final StringProperty activo;

    public Profesor() {
        this.id_profesor = new SimpleIntegerProperty();
        this.documento_identidad = new SimpleStringProperty();
        this.id_tipo_documento = new SimpleIntegerProperty();
        this.nombres = new SimpleStringProperty();
        this.apellidos = new SimpleStringProperty();
        this.email_institucional = new SimpleStringProperty();
        this.telefono = new SimpleStringProperty();
        this.fecha_vinculacion = new SimpleObjectProperty<>();
        this.horas_minimas = new SimpleIntegerProperty();
        this.horas_maximas = new SimpleIntegerProperty();
        this.activo = new SimpleStringProperty();
    }

    public int getId_profesor() { return id_profesor.get(); }
    public void setId_profesor(int id_profesor) { this.id_profesor.set(id_profesor); }
    public IntegerProperty id_profesorProperty() { return id_profesor; }

    public String getDocumento_identidad() { return documento_identidad.get(); }
    public void setDocumento_identidad(String documento_identidad) { this.documento_identidad.set(documento_identidad); }
    public StringProperty documento_identidadProperty() { return documento_identidad; }

    public int getId_tipo_documento() { return id_tipo_documento.get(); }
    public void setId_tipo_documento(int id_tipo_documento) { this.id_tipo_documento.set(id_tipo_documento); }
    public IntegerProperty id_tipo_documentoProperty() { return id_tipo_documento; }

    public String getNombres() { return nombres.get(); }
    public void setNombres(String nombres) { this.nombres.set(nombres); }
    public StringProperty nombresProperty() { return nombres; }

    public String getApellidos() { return apellidos.get(); }
    public void setApellidos(String apellidos) { this.apellidos.set(apellidos); }
    public StringProperty apellidosProperty() { return apellidos; }

    public String getEmail_institucional() { return email_institucional.get(); }
    public void setEmail_institucional(String email_institucional) { this.email_institucional.set(email_institucional); }
    public StringProperty email_institucionalProperty() { return email_institucional; }

    public String getTelefono() { return telefono.get(); }
    public void setTelefono(String telefono) { this.telefono.set(telefono); }
    public StringProperty telefonoProperty() { return telefono; }

    public LocalDate getFecha_vinculacion() { return fecha_vinculacion.get(); }
    public void setFecha_vinculacion(LocalDate fecha_vinculacion) { this.fecha_vinculacion.set(fecha_vinculacion); }
    public ObjectProperty<LocalDate> fecha_vinculacionProperty() { return fecha_vinculacion; }

    public int getHoras_minimas() { return horas_minimas.get(); }
    public void setHoras_minimas(int horas_minimas) { this.horas_minimas.set(horas_minimas); }
    public IntegerProperty horas_minimasProperty() { return horas_minimas; }

    public int getHoras_maximas() { return horas_maximas.get(); }
    public void setHoras_maximas(int horas_maximas) { this.horas_maximas.set(horas_maximas); }
    public IntegerProperty horas_maximasProperty() { return horas_maximas; }

    public String getActivo() { return activo.get(); }
    public void setActivo(String activo) { this.activo.set(activo); }
    public StringProperty activoProperty() { return activo; }
}
