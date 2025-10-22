package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;

public class TipoRequisitoEspecial {
    private final IntegerProperty id_tipo_requisito;
    private final StringProperty codigo_tipo;
    private final StringProperty nombre_tipo;
    private final StringProperty descripcion;

    public TipoRequisitoEspecial() {
        this.id_tipo_requisito = new SimpleIntegerProperty();
        this.codigo_tipo = new SimpleStringProperty();
        this.nombre_tipo = new SimpleStringProperty();
        this.descripcion = new SimpleStringProperty();
    }

    public int getId_tipo_requisito() { return id_tipo_requisito.get(); }
    public void setId_tipo_requisito(int id_tipo_requisito) { this.id_tipo_requisito.set(id_tipo_requisito); }
    public IntegerProperty id_tipo_requisitoProperty() { return id_tipo_requisito; }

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