package co.edu.uniquindio.universidadbases.model;
import javafx.beans.property.*;


public class Municipio {
    private final IntegerProperty id_municipio;
    private final StringProperty codigo_dane;
    private final StringProperty nombre_municipio;

    public Municipio() {
        this.id_municipio = new SimpleIntegerProperty();
        this.codigo_dane = new SimpleStringProperty();
        this.nombre_municipio = new SimpleStringProperty();
    }

    public Municipio(int id_municipio, String codigo_dane, String nombre_municipio) {
        this();
        setId_municipio(id_municipio);
        setCodigo_dane(codigo_dane);
        setNombre_municipio(nombre_municipio);
    }

    // Getters y Setters
    public int getId_municipio() {
        return id_municipio.get();
    }

    public void setId_municipio(int id_municipio) {
        this.id_municipio.set(id_municipio);
    }

    public IntegerProperty id_municipioProperty() {
        return id_municipio;
    }

    public String getCodigo_dane() {
        return codigo_dane.get();
    }

    public void setCodigo_dane(String codigo_dane) {
        this.codigo_dane.set(codigo_dane);
    }

    public StringProperty codigo_daneProperty() {
        return codigo_dane;
    }

    public String getNombre_municipio() {
        return nombre_municipio.get();
    }

    public void setNombre_municipio(String nombre_municipio) {
        this.nombre_municipio.set(nombre_municipio);
    }

    public StringProperty nombre_municipioProperty() {
        return nombre_municipio;
    }

    @Override
    public String toString() {
        return nombre_municipio.get();
    }
}