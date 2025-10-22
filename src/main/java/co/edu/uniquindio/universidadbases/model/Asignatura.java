package co.edu.uniquindio.universidadbases.model;


import javafx.beans.property.*;

public class Asignatura {
    private final IntegerProperty id_asignatura;
    private final StringProperty codigo_asignatura;
    private final StringProperty nombre_asignatura;
    private final IntegerProperty creditos;
    private final IntegerProperty horas_semanales;
    private final IntegerProperty id_tipo_asignatura;
    private final IntegerProperty id_programa;
    private final IntegerProperty semestre_sugerido;
    private final StringProperty obligatoria;
    private final StringProperty descripcion;
    private final StringProperty activa;

    public Asignatura() {
        this.id_asignatura = new SimpleIntegerProperty();
        this.codigo_asignatura = new SimpleStringProperty();
        this.nombre_asignatura = new SimpleStringProperty();
        this.creditos = new SimpleIntegerProperty();
        this.horas_semanales = new SimpleIntegerProperty();
        this.id_tipo_asignatura = new SimpleIntegerProperty();
        this.id_programa = new SimpleIntegerProperty();
        this.semestre_sugerido = new SimpleIntegerProperty();
        this.obligatoria = new SimpleStringProperty();
        this.descripcion = new SimpleStringProperty();
        this.activa = new SimpleStringProperty();
    }

    public int getId_asignatura() { return id_asignatura.get(); }
    public void setId_asignatura(int id_asignatura) { this.id_asignatura.set(id_asignatura); }
    public IntegerProperty id_asignaturaProperty() { return id_asignatura; }

    public String getCodigo_asignatura() { return codigo_asignatura.get(); }
    public void setCodigo_asignatura(String codigo_asignatura) { this.codigo_asignatura.set(codigo_asignatura); }
    public StringProperty codigo_asignaturaProperty() { return codigo_asignatura; }

    public String getNombre_asignatura() { return nombre_asignatura.get(); }
    public void setNombre_asignatura(String nombre_asignatura) { this.nombre_asignatura.set(nombre_asignatura); }
    public StringProperty nombre_asignaturaProperty() { return nombre_asignatura; }

    public int getCreditos() { return creditos.get(); }
    public void setCreditos(int creditos) { this.creditos.set(creditos); }
    public IntegerProperty creditosProperty() { return creditos; }

    public int getHoras_semanales() { return horas_semanales.get(); }
    public void setHoras_semanales(int horas_semanales) { this.horas_semanales.set(horas_semanales); }
    public IntegerProperty horas_semanalesProperty() { return horas_semanales; }

    public int getId_tipo_asignatura() { return id_tipo_asignatura.get(); }
    public void setId_tipo_asignatura(int id_tipo_asignatura) { this.id_tipo_asignatura.set(id_tipo_asignatura); }
    public IntegerProperty id_tipo_asignaturaProperty() { return id_tipo_asignatura; }

    public int getId_programa() { return id_programa.get(); }
    public void setId_programa(int id_programa) { this.id_programa.set(id_programa); }
    public IntegerProperty id_programaProperty() { return id_programa; }

    public int getSemestre_sugerido() { return semestre_sugerido.get(); }
    public void setSemestre_sugerido(int semestre_sugerido) { this.semestre_sugerido.set(semestre_sugerido); }
    public IntegerProperty semestre_sugeridoProperty() { return semestre_sugerido; }

    public String getObligatoria() { return obligatoria.get(); }
    public void setObligatoria(String obligatoria) { this.obligatoria.set(obligatoria); }
    public StringProperty obligatoriaProperty() { return obligatoria; }

    public String getDescripcion() { return descripcion.get(); }
    public void setDescripcion(String descripcion) { this.descripcion.set(descripcion); }
    public StringProperty descripcionProperty() { return descripcion; }

    public String getActiva() { return activa.get(); }
    public void setActiva(String activa) { this.activa.set(activa); }
    public StringProperty activaProperty() { return activa; }
}