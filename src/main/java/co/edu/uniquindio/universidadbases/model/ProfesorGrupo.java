package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class ProfesorGrupo {
    private final IntegerProperty id_profesor;
    private final IntegerProperty id_grupo;
    private final StringProperty tipo_participacion;
    private final IntegerProperty horas_asignadas;

    public ProfesorGrupo() {
        this.id_profesor = new SimpleIntegerProperty();
        this.id_grupo = new SimpleIntegerProperty();
        this.tipo_participacion = new SimpleStringProperty();
        this.horas_asignadas = new SimpleIntegerProperty();
    }

    public int getId_profesor() { return id_profesor.get(); }
    public void setId_profesor(int id_profesor) { this.id_profesor.set(id_profesor); }
    public IntegerProperty id_profesorProperty() { return id_profesor; }

    public int getId_grupo() { return id_grupo.get(); }
    public void setId_grupo(int id_grupo) { this.id_grupo.set(id_grupo); }
    public IntegerProperty id_grupoProperty() { return id_grupo; }

    public String getTipo_participacion() { return tipo_participacion.get(); }
    public void setTipo_participacion(String tipo_participacion) { this.tipo_participacion.set(tipo_participacion); }
    public StringProperty tipo_participacionProperty() { return tipo_participacion; }

    public int getHoras_asignadas() { return horas_asignadas.get(); }
    public void setHoras_asignadas(int horas_asignadas) { this.horas_asignadas.set(horas_asignadas); }
    public IntegerProperty horas_asignadasProperty() { return horas_asignadas; }
}
