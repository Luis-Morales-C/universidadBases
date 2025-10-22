package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class TipoDocumento {
    private final IntegerProperty idTipoDocumento;
    private final StringProperty codigoTipo;
    private final StringProperty nombreTipo;
    private final StringProperty descripcion;

    public TipoDocumento() {
        this(0, "", "", "");
    }

    public TipoDocumento(int id, String codigo, String nombre, String descripcion) {
        this.idTipoDocumento = new SimpleIntegerProperty(id);
        this.codigoTipo = new SimpleStringProperty(codigo);
        this.nombreTipo = new SimpleStringProperty(nombre);
        this.descripcion = new SimpleStringProperty(descripcion);
    }

    public int getIdTipoDocumento() { return idTipoDocumento.get(); }
    public void setIdTipoDocumento(int value) { idTipoDocumento.set(value); }
    public IntegerProperty idTipoDocumentoProperty() { return idTipoDocumento; }

    public String getCodigoTipo() { return codigoTipo.get(); }
    public void setCodigoTipo(String value) { codigoTipo.set(value); }
    public StringProperty codigoTipoProperty() { return codigoTipo; }

    public String getNombreTipo() { return nombreTipo.get(); }
    public void setNombreTipo(String value) { nombreTipo.set(value); }
    public StringProperty nombreTipoProperty() { return nombreTipo; }

    public String getDescripcion() { return descripcion.get(); }
    public void setDescripcion(String value) { descripcion.set(value); }
    public StringProperty descripcionProperty() { return descripcion; }

    @Override
    public String toString() {
        return nombreTipo.get();
    }
}