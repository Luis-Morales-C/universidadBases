package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;

public class TipoPrograma {
    private final IntegerProperty id_tipo_programa;
    private final StringProperty codigo_tipo;
    private final StringProperty nombre_tipo;
    private final StringProperty descripcion;

    public TipoPrograma() {
        this.id_tipo_programa = new SimpleIntegerProperty();
        this.codigo_tipo = new SimpleStringProperty();
        this.nombre_tipo = new SimpleStringProperty();
        this.descripcion = new SimpleStringProperty();
    }

    public int getId_tipo_programa() { return id_tipo_programa.get(); }
    public void setId_tipo_programa(int id_tipo_programa) { this.id_tipo_programa.set(id_tipo_programa); }
    public IntegerProperty id_tipo_programaProperty() { return id_tipo_programa; }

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