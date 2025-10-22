package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class TipoAsignatura {
    private final IntegerProperty id_tipo_asignatura;
    private final StringProperty codigo_tipo;
    private final StringProperty nombre_tipo;
    private final StringProperty descripcion;

    public TipoAsignatura() {
        this.id_tipo_asignatura = new SimpleIntegerProperty();
        this.codigo_tipo = new SimpleStringProperty();
        this.nombre_tipo = new SimpleStringProperty();
        this.descripcion = new SimpleStringProperty();
    }

    public int getId_tipo_asignatura() { return id_tipo_asignatura.get(); }
    public void setId_tipo_asignatura(int id_tipo_asignatura) { this.id_tipo_asignatura.set(id_tipo_asignatura); }
    public IntegerProperty id_tipo_asignaturaProperty() { return id_tipo_asignatura; }

    public String getCodigo_tipo() { return codigo_tipo.get(); }
    public void setCodigo_tipo(String codigo_tipo) { this.codigo_tipo.set(codigo_tipo); }
    public StringProperty codigo_tipoProperty() { return codigo_tipo; }

    public String getNombre_tipo() { return nombre_tipo.get(); }
    public void setNombre_tipo(String nombre_tipo) { this.nombre_tipo.set(nombre_tipo); }
    public StringProperty nombre_tipoProperty() { return nombre_tipo; }

    public String getDescripcion() { return descripcion.get(); }
    public void setDescripcion(String descripcion) { this.descripcion.set(descripcion); }
    public StringProperty descripcionProperty() { return descripcion; }
}

