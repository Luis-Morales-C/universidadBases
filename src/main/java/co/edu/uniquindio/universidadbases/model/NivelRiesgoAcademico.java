package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class NivelRiesgoAcademico {
    private final IntegerProperty id_nivel_riesgo;
    private final IntegerProperty nivel_riesgo;
    private final StringProperty nombre_nivel;
    private final StringProperty descripcion;
    private final IntegerProperty creditos_maximos;

    public NivelRiesgoAcademico() {
        this.id_nivel_riesgo = new SimpleIntegerProperty();
        this.nivel_riesgo = new SimpleIntegerProperty();
        this.nombre_nivel = new SimpleStringProperty();
        this.descripcion = new SimpleStringProperty();
        this.creditos_maximos = new SimpleIntegerProperty();
    }

    public int getId_nivel_riesgo() { return id_nivel_riesgo.get(); }
    public void setId_nivel_riesgo(int id_nivel_riesgo) { this.id_nivel_riesgo.set(id_nivel_riesgo); }
    public IntegerProperty id_nivel_riesgoProperty() { return id_nivel_riesgo; }

    public int getNivel_riesgo() { return nivel_riesgo.get(); }
    public void setNivel_riesgo(int nivel_riesgo) { this.nivel_riesgo.set(nivel_riesgo); }
    public IntegerProperty nivel_riesgoProperty() { return nivel_riesgo; }

    public String getNombre_nivel() { return nombre_nivel.get(); }
    public void setNombre_nivel(String nombre_nivel) { this.nombre_nivel.set(nombre_nivel); }
    public StringProperty nombre_nivelProperty() { return nombre_nivel; }

    public String getDescripcion() { return descripcion.get(); }
    public void setDescripcion(String descripcion) { this.descripcion.set(descripcion); }
    public StringProperty descripcionProperty() { return descripcion; }

    public int getCreditos_maximos() { return creditos_maximos.get(); }
    public void setCreditos_maximos(int creditos_maximos) { this.creditos_maximos.set(creditos_maximos); }
    public IntegerProperty creditos_maximosProperty() { return creditos_maximos; }
}
