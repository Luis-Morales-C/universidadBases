package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class ReglaEvaluacion {
    private final IntegerProperty id_regla;
    private final IntegerProperty id_grupo;
    private final StringProperty nombre_item;
    private final DoubleProperty porcentaje;
    private final IntegerProperty orden_item;
    private final ObjectProperty<LocalDate> fecha_inicio;
    private final ObjectProperty<LocalDate> fecha_fin;
    private final StringProperty activa;

    public ReglaEvaluacion() {
        this.id_regla = new SimpleIntegerProperty();
        this.id_grupo = new SimpleIntegerProperty();
        this.nombre_item = new SimpleStringProperty();
        this.porcentaje = new SimpleDoubleProperty();
        this.orden_item = new SimpleIntegerProperty();
        this.fecha_inicio = new SimpleObjectProperty<>();
        this.fecha_fin = new SimpleObjectProperty<>();
        this.activa = new SimpleStringProperty();
    }

    public int getId_regla() { return id_regla.get(); }
    public void setId_regla(int id_regla) { this.id_regla.set(id_regla); }
    public IntegerProperty id_reglaProperty() { return id_regla; }

    public int getId_grupo() { return id_grupo.get(); }
    public void setId_grupo(int id_grupo) { this.id_grupo.set(id_grupo); }
    public IntegerProperty id_grupoProperty() { return id_grupo; }

    public String getNombre_item() { return nombre_item.get(); }
    public void setNombre_item(String nombre_item) { this.nombre_item.set(nombre_item); }
    public StringProperty nombre_itemProperty() { return nombre_item; }

    public double getPorcentaje() { return porcentaje.get(); }
    public void setPorcentaje(double porcentaje) { this.porcentaje.set(porcentaje); }
    public DoubleProperty porcentajeProperty() { return porcentaje; }

    public int getOrden_item() { return orden_item.get(); }
    public void setOrden_item(int orden_item) { this.orden_item.set(orden_item); }
    public IntegerProperty orden_itemProperty() { return orden_item; }

    public LocalDate getFecha_inicio() { return fecha_inicio.get(); }
    public void setFecha_inicio(LocalDate fecha_inicio) { this.fecha_inicio.set(fecha_inicio); }
    public ObjectProperty<LocalDate> fecha_inicioProperty() { return fecha_inicio; }

    public LocalDate getFecha_fin() { return fecha_fin.get(); }
    public void setFecha_fin(LocalDate fecha_fin) { this.fecha_fin.set(fecha_fin); }
    public ObjectProperty<LocalDate> fecha_finProperty() { return fecha_fin; }

    public String getActiva() { return activa.get(); }
    public void setActiva(String activa) { this.activa.set(activa); }
    public StringProperty activaProperty() { return activa; }
}
