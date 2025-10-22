package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Facultad {
    private final IntegerProperty id_facultad;
    private final StringProperty nombre_facultad;
    private final IntegerProperty id_decano;
    private final StringProperty email_facultad;
    private final ObjectProperty<LocalDate> fecha_creacion;

    public Facultad() {
        this.id_facultad = new SimpleIntegerProperty();
        this.nombre_facultad = new SimpleStringProperty();
        this.id_decano = new SimpleIntegerProperty();
        this.email_facultad = new SimpleStringProperty();
        this.fecha_creacion = new SimpleObjectProperty<>();
    }

    public int getId_facultad() { return id_facultad.get(); }
    public void setId_facultad(int id_facultad) { this.id_facultad.set(id_facultad); }
    public IntegerProperty id_facultadProperty() { return id_facultad; }

    public String getNombre_facultad() { return nombre_facultad.get(); }
    public void setNombre_facultad(String nombre_facultad) { this.nombre_facultad.set(nombre_facultad); }
    public StringProperty nombre_facultadProperty() { return nombre_facultad; }

    public int getId_decano() { return id_decano.get(); }
    public void setId_decano(int id_decano) { this.id_decano.set(id_decano); }
    public IntegerProperty id_decanoProperty() { return id_decano; }

    public String getEmail_facultad() { return email_facultad.get(); }
    public void setEmail_facultad(String email_facultad) { this.email_facultad.set(email_facultad); }
    public StringProperty email_facultadProperty() { return email_facultad; }

    public LocalDate getFecha_creacion() { return fecha_creacion.get(); }
    public void setFecha_creacion(LocalDate fecha_creacion) { this.fecha_creacion.set(fecha_creacion); }
    public ObjectProperty<LocalDate> fecha_creacionProperty() { return fecha_creacion; }
}
