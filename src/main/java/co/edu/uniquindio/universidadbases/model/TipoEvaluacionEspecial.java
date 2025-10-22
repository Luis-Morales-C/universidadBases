package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;

public class TipoEvaluacionEspecial {
    private final IntegerProperty id_tipo_evaluacion;
    private final StringProperty codigo_tipo;
    private final StringProperty nombre_tipo;
    private final StringProperty descripcion;
    private final DoubleProperty costo_base;

    public TipoEvaluacionEspecial() {
        this.id_tipo_evaluacion = new SimpleIntegerProperty();
        this.codigo_tipo = new SimpleStringProperty();
        this.nombre_tipo = new SimpleStringProperty();
        this.descripcion = new SimpleStringProperty();
        this.costo_base = new SimpleDoubleProperty();
    }

    public int getId_tipo_evaluacion() { return id_tipo_evaluacion.get(); }
    public void setId_tipo_evaluacion(int id_tipo_evaluacion) { this.id_tipo_evaluacion.set(id_tipo_evaluacion); }
    public IntegerProperty id_tipo_evaluacionProperty() { return id_tipo_evaluacion; }

    public String getCodigo_tipo() { return codigo_tipo.get(); }
    public void setCodigo_tipo(String codigo_tipo) { this.codigo_tipo.set(codigo_tipo); }
    public StringProperty codigo_tipoProperty() { return codigo_tipo; }

    public String getNombre_tipo() { return nombre_tipo.get(); }
    public void setNombre_tipo(String nombre_tipo) { this.nombre_tipo.set(nombre_tipo); }
    public StringProperty nombre_tipoProperty() { return nombre_tipo; }

    public String getDescripcion() { return descripcion.get(); }
    public void setDescripcion(String descripcion) { this.descripcion.set(descripcion); }
    public StringProperty descripcionProperty() { return descripcion; }

    public double getCosto_base() { return costo_base.get(); }
    public void setCosto_base(double costo_base) { this.costo_base.set(costo_base); }
    public DoubleProperty costo_baseProperty() { return costo_base; }
}

