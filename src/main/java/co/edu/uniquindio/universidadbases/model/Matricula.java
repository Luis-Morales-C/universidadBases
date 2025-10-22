package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Matricula {
    private final IntegerProperty id_matricula;
    private final IntegerProperty id_estudiante;
    private final IntegerProperty id_periodo;
    private final ObjectProperty<LocalDate> fecha_matricula;
    private final IntegerProperty creditos_inscritos;
    private final DoubleProperty valor_matricula;
    private final StringProperty estado_matricula;
    private final StringProperty observaciones;

    public Matricula() {
        this.id_matricula = new SimpleIntegerProperty();
        this.id_estudiante = new SimpleIntegerProperty();
        this.id_periodo = new SimpleIntegerProperty();
        this.fecha_matricula = new SimpleObjectProperty<>();
        this.creditos_inscritos = new SimpleIntegerProperty();
        this.valor_matricula = new SimpleDoubleProperty();
        this.estado_matricula = new SimpleStringProperty();
        this.observaciones = new SimpleStringProperty();
    }

    public int getId_matricula() { return id_matricula.get(); }
    public void setId_matricula(int id_matricula) { this.id_matricula.set(id_matricula); }
    public IntegerProperty id_matriculaProperty() { return id_matricula; }

    public int getId_estudiante() { return id_estudiante.get(); }
    public void setId_estudiante(int id_estudiante) { this.id_estudiante.set(id_estudiante); }
    public IntegerProperty id_estudianteProperty() { return id_estudiante; }

    public int getId_periodo() { return id_periodo.get(); }
    public void setId_periodo(int id_periodo) { this.id_periodo.set(id_periodo); }
    public IntegerProperty id_periodoProperty() { return id_periodo; }

    public LocalDate getFecha_matricula() { return fecha_matricula.get(); }
    public void setFecha_matricula(LocalDate fecha_matricula) { this.fecha_matricula.set(fecha_matricula); }
    public ObjectProperty<LocalDate> fecha_matriculaProperty() { return fecha_matricula; }

    public int getCreditos_inscritos() { return creditos_inscritos.get(); }
    public void setCreditos_inscritos(int creditos_inscritos) { this.creditos_inscritos.set(creditos_inscritos); }
    public IntegerProperty creditos_inscritosProperty() { return creditos_inscritos; }

    public double getValor_matricula() { return valor_matricula.get(); }
    public void setValor_matricula(double valor_matricula) { this.valor_matricula.set(valor_matricula); }
    public DoubleProperty valor_matriculaProperty() { return valor_matricula; }

    public String getEstado_matricula() { return estado_matricula.get(); }
    public void setEstado_matricula(String estado_matricula) { this.estado_matricula.set(estado_matricula); }
    public StringProperty estado_matriculaProperty() { return estado_matricula; }

    public String getObservaciones() { return observaciones.get(); }
    public void setObservaciones(String observaciones) { this.observaciones.set(observaciones); }
    public StringProperty observacionesProperty() { return observaciones; }
}
