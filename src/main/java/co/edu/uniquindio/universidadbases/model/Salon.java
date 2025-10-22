package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;

public class Salon {
    private final IntegerProperty id_salon;
    private final StringProperty codigo_salon;
    private final StringProperty nombre_salon;
    private final IntegerProperty capacidad_maxima;
    private final IntegerProperty id_tipo_salon;
    private final IntegerProperty id_sede;
    private final StringProperty activo;

    public Salon() {
        this.id_salon = new SimpleIntegerProperty();
        this.codigo_salon = new SimpleStringProperty();
        this.nombre_salon = new SimpleStringProperty();
        this.capacidad_maxima = new SimpleIntegerProperty();
        this.id_tipo_salon = new SimpleIntegerProperty();
        this.id_sede = new SimpleIntegerProperty();
        this.activo = new SimpleStringProperty();
    }

    public int getId_salon() { return id_salon.get(); }
    public void setId_salon(int id_salon) { this.id_salon.set(id_salon); }
    public IntegerProperty id_salonProperty() { return id_salon; }

    public String getCodigo_salon() { return codigo_salon.get(); }
    public void setCodigo_salon(String codigo_salon) { this.codigo_salon.set(codigo_salon); }
    public StringProperty codigo_salonProperty() { return codigo_salon; }

    public String getNombre_salon() { return nombre_salon.get(); }
    public void setNombre_salon(String nombre_salon) { this.nombre_salon.set(nombre_salon); }
    public StringProperty nombre_salonProperty() { return nombre_salon; }

    public int getCapacidad_maxima() { return capacidad_maxima.get(); }
    public void setCapacidad_maxima(int capacidad_maxima) { this.capacidad_maxima.set(capacidad_maxima); }
    public IntegerProperty capacidad_maximaProperty() { return capacidad_maxima; }

    public int getId_tipo_salon() { return id_tipo_salon.get(); }
    public void setId_tipo_salon(int id_tipo_salon) { this.id_tipo_salon.set(id_tipo_salon); }
    public IntegerProperty id_tipo_salonProperty() { return id_tipo_salon; }

    public int getId_sede() { return id_sede.get(); }
    public void setId_sede(int id_sede) { this.id_sede.set(id_sede); }
    public IntegerProperty id_sedeProperty() { return id_sede; }

    public String getActivo() { return activo.get(); }
    public void setActivo(String activo) { this.activo.set(activo); }
    public StringProperty activoProperty() { return activo; }
}