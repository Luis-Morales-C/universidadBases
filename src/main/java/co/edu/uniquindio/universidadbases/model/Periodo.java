package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Periodo {
    private final IntegerProperty id_periodo;
    private final StringProperty codigo_periodo;
    private final StringProperty nombre_periodo;
    private final ObjectProperty<LocalDate> fecha_inicio;
    private final ObjectProperty<LocalDate> fecha_fin;
    private final ObjectProperty<LocalDate> fecha_inicio_matriculas;
    private final ObjectProperty<LocalDate> fecha_fin_matriculas;
    private final ObjectProperty<LocalDate> fecha_cierre_notas;
    private final StringProperty activo;

    public Periodo() {
        this.id_periodo = new SimpleIntegerProperty();
        this.codigo_periodo = new SimpleStringProperty();
        this.nombre_periodo = new SimpleStringProperty();
        this.fecha_inicio = new SimpleObjectProperty<>();
        this.fecha_fin = new SimpleObjectProperty<>();
        this.fecha_inicio_matriculas = new SimpleObjectProperty<>();
        this.fecha_fin_matriculas = new SimpleObjectProperty<>();
        this.fecha_cierre_notas = new SimpleObjectProperty<>();
        this.activo = new SimpleStringProperty();
    }

    public int getId_periodo() { return id_periodo.get(); }
    public void setId_periodo(int id_periodo) { this.id_periodo.set(id_periodo); }
    public IntegerProperty id_periodoProperty() { return id_periodo; }

    public String getCodigo_periodo() { return codigo_periodo.get(); }
    public void setCodigo_periodo(String codigo_periodo) { this.codigo_periodo.set(codigo_periodo); }
    public StringProperty codigo_periodoProperty() { return codigo_periodo; }

    public String getNombre_periodo() { return nombre_periodo.get(); }
    public void setNombre_periodo(String nombre_periodo) { this.nombre_periodo.set(nombre_periodo); }
    public StringProperty nombre_periodoProperty() { return nombre_periodo; }

    public LocalDate getFecha_inicio() { return fecha_inicio.get(); }
    public void setFecha_inicio(LocalDate fecha_inicio) { this.fecha_inicio.set(fecha_inicio); }
    public ObjectProperty<LocalDate> fecha_inicioProperty() { return fecha_inicio; }

    public LocalDate getFecha_fin() { return fecha_fin.get(); }
    public void setFecha_fin(LocalDate fecha_fin) { this.fecha_fin.set(fecha_fin); }
    public ObjectProperty<LocalDate> fecha_finProperty() { return fecha_fin; }

    public LocalDate getFecha_inicio_matriculas() { return fecha_inicio_matriculas.get(); }
    public void setFecha_inicio_matriculas(LocalDate fecha_inicio_matriculas) { this.fecha_inicio_matriculas.set(fecha_inicio_matriculas); }
    public ObjectProperty<LocalDate> fecha_inicio_matriculasProperty() { return fecha_inicio_matriculas; }

    public LocalDate getFecha_fin_matriculas() { return fecha_fin_matriculas.get(); }
    public void setFecha_fin_matriculas(LocalDate fecha_fin_matriculas) { this.fecha_fin_matriculas.set(fecha_fin_matriculas); }
    public ObjectProperty<LocalDate> fecha_fin_matriculasProperty() { return fecha_fin_matriculas; }

    public LocalDate getFecha_cierre_notas() { return fecha_cierre_notas.get(); }
    public void setFecha_cierre_notas(LocalDate fecha_cierre_notas) { this.fecha_cierre_notas.set(fecha_cierre_notas); }
    public ObjectProperty<LocalDate> fecha_cierre_notasProperty() { return fecha_cierre_notas; }

    public String getActivo() { return activo.get(); }
    public void setActivo(String activo) { this.activo.set(activo); }
    public StringProperty activoProperty() { return activo; }
}
