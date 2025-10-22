package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;

public class NivelEducativo {
    private final IntegerProperty id_nivel_educativo;
    private final StringProperty codigo_nivel;
    private final StringProperty nombre_nivel;
    private final IntegerProperty orden_nivel;

    public NivelEducativo() {
        this.id_nivel_educativo = new SimpleIntegerProperty();
        this.codigo_nivel = new SimpleStringProperty();
        this.nombre_nivel = new SimpleStringProperty();
        this.orden_nivel = new SimpleIntegerProperty();
    }

    public int getId_nivel_educativo() { return id_nivel_educativo.get(); }
    public void setId_nivel_educativo(int id_nivel_educativo) { this.id_nivel_educativo.set(id_nivel_educativo); }
    public IntegerProperty id_nivel_educativoProperty() { return id_nivel_educativo; }

    public String getCodigo_nivel() { return codigo_nivel.get(); }
    public void setCodigo_nivel(String codigo_nivel) { this.codigo_nivel.set(codigo_nivel); }
    public StringProperty codigo_nivelProperty() { return codigo_nivel; }

    public String getNombre_nivel() { return nombre_nivel.get(); }
    public void setNombre_nivel(String nombre_nivel) { this.nombre_nivel.set(nombre_nivel); }
    public StringProperty nombre_nivelProperty() { return nombre_nivel; }

    public int getOrden_nivel() { return orden_nivel.get(); }
    public void setOrden_nivel(int orden_nivel) { this.orden_nivel.set(orden_nivel); }
    public IntegerProperty orden_nivelProperty() { return orden_nivel; }
}


