package co.edu.uniquindio.universidadbases.model;
import javafx.beans.property.*;
import java.time.LocalDate;

public class Estudiante {
    private final IntegerProperty id_estudiante;
    private final StringProperty codigo_estudiante;
    private final StringProperty documento_identidad;
    private final IntegerProperty id_tipo_documento;
    private final StringProperty nombres;
    private final StringProperty apellidos;
    private final StringProperty email_institucional;
    private final StringProperty telefono;
    private final ObjectProperty<LocalDate> fecha_ingreso;
    private final IntegerProperty id_programa;
    private final IntegerProperty id_sede;
    private final IntegerProperty creditos_aprobados;
    private final DoubleProperty promedio_acumulado;
    private final IntegerProperty semestre_actual;
    private final StringProperty activo;

    public Estudiante() {
        this.id_estudiante = new SimpleIntegerProperty();
        this.codigo_estudiante = new SimpleStringProperty();
        this.documento_identidad = new SimpleStringProperty();
        this.id_tipo_documento = new SimpleIntegerProperty();
        this.nombres = new SimpleStringProperty();
        this.apellidos = new SimpleStringProperty();
        this.email_institucional = new SimpleStringProperty();
        this.telefono = new SimpleStringProperty();
        this.fecha_ingreso = new SimpleObjectProperty<>();
        this.id_programa = new SimpleIntegerProperty();
        this.id_sede = new SimpleIntegerProperty();
        this.creditos_aprobados = new SimpleIntegerProperty();
        this.promedio_acumulado = new SimpleDoubleProperty();
        this.semestre_actual = new SimpleIntegerProperty();
        this.activo = new SimpleStringProperty();
    }

    public int getId_estudiante() { return id_estudiante.get(); }
    public void setId_estudiante(int id_estudiante) { this.id_estudiante.set(id_estudiante); }
    public IntegerProperty id_estudianteProperty() { return id_estudiante; }

    public String getCodigo_estudiante() { return codigo_estudiante.get(); }
    public void setCodigo_estudiante(String codigo_estudiante) { this.codigo_estudiante.set(codigo_estudiante); }
    public StringProperty codigo_estudianteProperty() { return codigo_estudiante; }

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

    public LocalDate getFecha_ingreso() { return fecha_ingreso.get(); }
    public void setFecha_ingreso(LocalDate fecha_ingreso) { this.fecha_ingreso.set(fecha_ingreso); }
    public ObjectProperty<LocalDate> fecha_ingresoProperty() { return fecha_ingreso; }

    public int getId_programa() { return id_programa.get(); }
    public void setId_programa(int id_programa) { this.id_programa.set(id_programa); }
    public IntegerProperty id_programaProperty() { return id_programa; }

    public int getId_sede() { return id_sede.get(); }
    public void setId_sede(int id_sede) { this.id_sede.set(id_sede); }
    public IntegerProperty id_sedeProperty() { return id_sede; }

    public int getCreditos_aprobados() { return creditos_aprobados.get(); }
    public void setCreditos_aprobados(int creditos_aprobados) { this.creditos_aprobados.set(creditos_aprobados); }
    public IntegerProperty creditos_aprobadosProperty() { return creditos_aprobados; }

    public double getPromedio_acumulado() { return promedio_acumulado.get(); }
    public void setPromedio_acumulado(double promedio_acumulado) { this.promedio_acumulado.set(promedio_acumulado); }
    public DoubleProperty promedio_acumuladoProperty() { return promedio_acumulado; }

    public int getSemestre_actual() { return semestre_actual.get(); }
    public void setSemestre_actual(int semestre_actual) { this.semestre_actual.set(semestre_actual); }
    public IntegerProperty semestre_actualProperty() { return semestre_actual; }

    public String getActivo() { return activo.get(); }
    public void setActivo(String activo) { this.activo.set(activo); }
    public StringProperty activoProperty() { return activo; }
}

