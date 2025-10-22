package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class RequisitoEspecialAsignatura {
    private final IntegerProperty id_requisito_especial;
    private final IntegerProperty id_asignatura;
    private final IntegerProperty id_tipo_requisito;
    private final DoubleProperty porcentaje_creditos_minimo;
    private final StringProperty descripcion;

    public RequisitoEspecialAsignatura() {
        this.id_requisito_especial = new SimpleIntegerProperty();
        this.id_asignatura = new SimpleIntegerProperty();
        this.id_tipo_requisito = new SimpleIntegerProperty();
        this.porcentaje_creditos_minimo = new SimpleDoubleProperty();
        this.descripcion = new SimpleStringProperty();
    }

    public int getId_requisito_especial() { return id_requisito_especial.get(); }
    public void setId_requisito_especial(int id_requisito_especial) { this.id_requisito_especial.set(id_requisito_especial); }
    public IntegerProperty id_requisito_especialProperty() { return id_requisito_especial; }

    public int getId_asignatura() { return id_asignatura.get(); }
    public void setId_asignatura(int id_asignatura) { this.id_asignatura.set(id_asignatura); }
    public IntegerProperty id_asignaturaProperty() { return id_asignatura; }

    public int getId_tipo_requisito() { return id_tipo_requisito.get(); }
    public void setId_tipo_requisito(int id_tipo_requisito) { this.id_tipo_requisito.set(id_tipo_requisito); }
    public IntegerProperty id_tipo_requisitoProperty() { return id_tipo_requisito; }

    public double getPorcentaje_creditos_minimo() { return porcentaje_creditos_minimo.get(); }
    public void setPorcentaje_creditos_minimo(double porcentaje_creditos_minimo) { this.porcentaje_creditos_minimo.set(porcentaje_creditos_minimo); }
    public DoubleProperty porcentaje_creditos_minimoProperty() { return porcentaje_creditos_minimo; }

    public String getDescripcion() { return descripcion.get(); }
    public void setDescripcion(String descripcion) { this.descripcion.set(descripcion); }
    public StringProperty descripcionProperty() { return descripcion; }
}
