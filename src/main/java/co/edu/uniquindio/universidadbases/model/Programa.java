package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class Programa {
    private final IntegerProperty id_programa;
    private final StringProperty codigo_programa;
    private final StringProperty nombre_programa;
    private final IntegerProperty creditos_totales;
    private final IntegerProperty id_tipo_programa;
    private final IntegerProperty id_facultad;
    private final IntegerProperty duracion_semestres;
    private final StringProperty activo;

    public Programa() {
        this.id_programa = new SimpleIntegerProperty();
        this.codigo_programa = new SimpleStringProperty();
        this.nombre_programa = new SimpleStringProperty();
        this.creditos_totales = new SimpleIntegerProperty();
        this.id_tipo_programa = new SimpleIntegerProperty();
        this.id_facultad = new SimpleIntegerProperty();
        this.duracion_semestres = new SimpleIntegerProperty();
        this.activo = new SimpleStringProperty();
    }

    public int getId_programa() { return id_programa.get(); }
    public void setId_programa(int id_programa) { this.id_programa.set(id_programa); }
    public IntegerProperty id_programaProperty() { return id_programa; }

    public String getCodigo_programa() { return codigo_programa.get(); }
    public void setCodigo_programa(String codigo_programa) { this.codigo_programa.set(codigo_programa); }
    public StringProperty codigo_programaProperty() { return codigo_programa; }

    public String getNombre_programa() { return nombre_programa.get(); }
    public void setNombre_programa(String nombre_programa) { this.nombre_programa.set(nombre_programa); }
    public StringProperty nombre_programaProperty() { return nombre_programa; }

    public int getCreditos_totales() { return creditos_totales.get(); }
    public void setCreditos_totales(int creditos_totales) { this.creditos_totales.set(creditos_totales); }
    public IntegerProperty creditos_totalesProperty() { return creditos_totales; }

    public int getId_tipo_programa() { return id_tipo_programa.get(); }
    public void setId_tipo_programa(int id_tipo_programa) { this.id_tipo_programa.set(id_tipo_programa); }
    public IntegerProperty id_tipo_programaProperty() { return id_tipo_programa; }

    public int getId_facultad() { return id_facultad.get(); }
    public void setId_facultad(int id_facultad) { this.id_facultad.set(id_facultad); }
    public IntegerProperty id_facultadProperty() { return id_facultad; }

    public int getDuracion_semestres() { return duracion_semestres.get(); }
    public void setDuracion_semestres(int duracion_semestres) { this.duracion_semestres.set(duracion_semestres); }
    public IntegerProperty duracion_semestresProperty() { return duracion_semestres; }

    public String getActivo() { return activo.get(); }
    public void setActivo(String activo) { this.activo.set(activo); }
    public StringProperty activoProperty() { return activo; }
}

