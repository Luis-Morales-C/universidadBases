package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Calificacion {
    private final IntegerProperty id_calificacion;
    private final IntegerProperty id_matricula_detalle;
    private final IntegerProperty id_regla;
    private final DoubleProperty nota;
    private final ObjectProperty<LocalDate> fecha_registro;
    private final IntegerProperty id_profesor_registra;
    private final StringProperty observaciones;

    public Calificacion() {
        this.id_calificacion = new SimpleIntegerProperty();
        this.id_matricula_detalle = new SimpleIntegerProperty();
        this.id_regla = new SimpleIntegerProperty();
        this.nota = new SimpleDoubleProperty();
        this.fecha_registro = new SimpleObjectProperty<>();
        this.id_profesor_registra = new SimpleIntegerProperty();
        this.observaciones = new SimpleStringProperty();
    }

    public int getId_calificacion() { return id_calificacion.get(); }
    public void setId_calificacion(int id_calificacion) { this.id_calificacion.set(id_calificacion); }
    public IntegerProperty id_calificacionProperty() { return id_calificacion; }

    public int getId_matricula_detalle() { return id_matricula_detalle.get(); }
    public void setId_matricula_detalle(int id_matricula_detalle) { this.id_matricula_detalle.set(id_matricula_detalle); }
    public IntegerProperty id_matricula_detalleProperty() { return id_matricula_detalle; }

    public int getId_regla() { return id_regla.get(); }
    public void setId_regla(int id_regla) { this.id_regla.set(id_regla); }
    public IntegerProperty id_reglaProperty() { return id_regla; }

    public double getNota() { return nota.get(); }
    public void setNota(double nota) { this.nota.set(nota); }
    public DoubleProperty notaProperty() { return nota; }

    public LocalDate getFecha_registro() { return fecha_registro.get(); }
    public void setFecha_registro(LocalDate fecha_registro) { this.fecha_registro.set(fecha_registro); }
    public ObjectProperty<LocalDate> fecha_registroProperty() { return fecha_registro; }

    public int getId_profesor_registra() { return id_profesor_registra.get(); }
    public void setId_profesor_registra(int id_profesor_registra) { this.id_profesor_registra.set(id_profesor_registra); }
    public IntegerProperty id_profesor_registraProperty() { return id_profesor_registra; }

    public String getObservaciones() { return observaciones.get(); }
    public void setObservaciones(String observaciones) { this.observaciones.set(observaciones); }
    public StringProperty observacionesProperty() { return observaciones; }
}
