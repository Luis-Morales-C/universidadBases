package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class CancelacionAsignatura {
    private final IntegerProperty id_cancelacion;
    private final IntegerProperty id_matricula_detalle;
    private final ObjectProperty<LocalDate> fecha_cancelacion;
    private final StringProperty motivo;

    public CancelacionAsignatura() {
        this.id_cancelacion = new SimpleIntegerProperty();
        this.id_matricula_detalle = new SimpleIntegerProperty();
        this.fecha_cancelacion = new SimpleObjectProperty<>();
        this.motivo = new SimpleStringProperty();
    }

    public int getId_cancelacion() { return id_cancelacion.get(); }
    public void setId_cancelacion(int id_cancelacion) { this.id_cancelacion.set(id_cancelacion); }
    public IntegerProperty id_cancelacionProperty() { return id_cancelacion; }

    public int getId_matricula_detalle() { return id_matricula_detalle.get(); }
    public void setId_matricula_detalle(int id_matricula_detalle) { this.id_matricula_detalle.set(id_matricula_detalle); }
    public IntegerProperty id_matricula_detalleProperty() { return id_matricula_detalle; }

    public LocalDate getFecha_cancelacion() { return fecha_cancelacion.get(); }
    public void setFecha_cancelacion(LocalDate fecha_cancelacion) { this.fecha_cancelacion.set(fecha_cancelacion); }
    public ObjectProperty<LocalDate> fecha_cancelacionProperty() { return fecha_cancelacion; }

    public String getMotivo() { return motivo.get(); }
    public void setMotivo(String motivo) { this.motivo.set(motivo); }
    public StringProperty motivoProperty() { return motivo; }
}
