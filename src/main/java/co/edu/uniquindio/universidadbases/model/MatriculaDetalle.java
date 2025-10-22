package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;

public class MatriculaDetalle {
    private final IntegerProperty id_matricula_detalle;
    private final IntegerProperty id_matricula;
    private final IntegerProperty id_grupo;
    private final StringProperty estado_inscripcion;
    private final IntegerProperty intento_numero;

    public MatriculaDetalle() {
        this.id_matricula_detalle = new SimpleIntegerProperty();
        this.id_matricula = new SimpleIntegerProperty();
        this.id_grupo = new SimpleIntegerProperty();
        this.estado_inscripcion = new SimpleStringProperty();
        this.intento_numero = new SimpleIntegerProperty();
    }

    public int getId_matricula_detalle() { return id_matricula_detalle.get(); }
    public void setId_matricula_detalle(int id_matricula_detalle) { this.id_matricula_detalle.set(id_matricula_detalle); }
    public IntegerProperty id_matricula_detalleProperty() { return id_matricula_detalle; }

    public int getId_matricula() { return id_matricula.get(); }
    public void setId_matricula(int id_matricula) { this.id_matricula.set(id_matricula); }
    public IntegerProperty id_matriculaProperty() { return id_matricula; }

    public int getId_grupo() { return id_grupo.get(); }
    public void setId_grupo(int id_grupo) { this.id_grupo.set(id_grupo); }
    public IntegerProperty id_grupoProperty() { return id_grupo; }

    public String getEstado_inscripcion() { return estado_inscripcion.get(); }
    public void setEstado_inscripcion(String estado_inscripcion) { this.estado_inscripcion.set(estado_inscripcion); }
    public StringProperty estado_inscripcionProperty() { return estado_inscripcion; }

    public int getIntento_numero() { return intento_numero.get(); }
    public void setIntento_numero(int intento_numero) { this.intento_numero.set(intento_numero); }
    public IntegerProperty intento_numeroProperty() { return intento_numero; }
}