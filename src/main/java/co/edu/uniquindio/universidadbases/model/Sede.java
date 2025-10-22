package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class Sede {
    private final IntegerProperty id_sede;
    private final StringProperty nombre_sede;
    private final StringProperty direccion;
    private final StringProperty telefono;
    private final IntegerProperty id_municipio;
    private final StringProperty activa;

    public Sede() {
        this.id_sede = new SimpleIntegerProperty();
        this.nombre_sede = new SimpleStringProperty();
        this.direccion = new SimpleStringProperty();
        this.telefono = new SimpleStringProperty();
        this.id_municipio = new SimpleIntegerProperty();
        this.activa = new SimpleStringProperty();
    }

    public int getId_sede() { return id_sede.get(); }
    public void setId_sede(int id_sede) { this.id_sede.set(id_sede); }
    public IntegerProperty id_sedeProperty() { return id_sede; }

    public String getNombre_sede() { return nombre_sede.get(); }
    public void setNombre_sede(String nombre_sede) { this.nombre_sede.set(nombre_sede); }
    public StringProperty nombre_sedeProperty() { return nombre_sede; }

    public String getDireccion() { return direccion.get(); }
    public void setDireccion(String direccion) { this.direccion.set(direccion); }
    public StringProperty direccionProperty() { return direccion; }

    public String getTelefono() { return telefono.get(); }
    public void setTelefono(String telefono) { this.telefono.set(telefono); }
    public StringProperty telefonoProperty() { return telefono; }

    public int getId_municipio() { return id_municipio.get(); }
    public void setId_municipio(int id_municipio) { this.id_municipio.set(id_municipio); }
    public IntegerProperty id_municipioProperty() { return id_municipio; }

    public String getActiva() { return activa.get(); }
    public void setActiva(String activa) { this.activa.set(activa); }
    public StringProperty activaProperty() { return activa; }
}