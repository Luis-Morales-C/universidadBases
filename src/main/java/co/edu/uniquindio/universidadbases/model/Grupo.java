package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;

public class Grupo {
    private final IntegerProperty id_grupo;
    private final IntegerProperty id_asignatura;
    private final IntegerProperty id_periodo;
    private final StringProperty numero_grupo;
    private final IntegerProperty cupo_maximo;
    private final IntegerProperty cupo_ocupado;
    private final StringProperty activo;

    public Grupo() {
        this.id_grupo = new SimpleIntegerProperty();
        this.id_asignatura = new SimpleIntegerProperty();
        this.id_periodo = new SimpleIntegerProperty();
        this.numero_grupo = new SimpleStringProperty();
        this.cupo_maximo = new SimpleIntegerProperty();
        this.cupo_ocupado = new SimpleIntegerProperty();
        this.activo = new SimpleStringProperty();
    }

    public int getId_grupo() { return id_grupo.get(); }
    public void setId_grupo(int id_grupo) { this.id_grupo.set(id_grupo); }
    public IntegerProperty id_grupoProperty() { return id_grupo; }

    public int getId_asignatura() { return id_asignatura.get(); }
    public void setId_asignatura(int id_asignatura) { this.id_asignatura.set(id_asignatura); }
    public IntegerProperty id_asignaturaProperty() { return id_asignatura; }

    public int getId_periodo() { return id_periodo.get(); }
    public void setId_periodo(int id_periodo) { this.id_periodo.set(id_periodo); }
    public IntegerProperty id_periodoProperty() { return id_periodo; }

    public String getNumero_grupo() { return numero_grupo.get(); }
    public void setNumero_grupo(String numero_grupo) { this.numero_grupo.set(numero_grupo); }
    public StringProperty numero_grupoProperty() { return numero_grupo; }

    public int getCupo_maximo() { return cupo_maximo.get(); }
    public void setCupo_maximo(int cupo_maximo) { this.cupo_maximo.set(cupo_maximo); }
    public IntegerProperty cupo_maximoProperty() { return cupo_maximo; }

    public int getCupo_ocupado() { return cupo_ocupado.get(); }
    public void setCupo_ocupado(int cupo_ocupado) { this.cupo_ocupado.set(cupo_ocupado); }
    public IntegerProperty cupo_ocupadoProperty() { return cupo_ocupado; }

    public String getActivo() { return activo.get(); }
    public void setActivo(String activo) { this.activo.set(activo); }
    public StringProperty activoProperty() { return activo; }
}