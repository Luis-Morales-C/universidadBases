package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class NotaDefinitiva {
    private final IntegerProperty id_nota_definitiva;
    private final IntegerProperty id_matricula_detalle;
    private final DoubleProperty nota_definitiva;
    private final StringProperty aprobada;
    private final ObjectProperty<LocalDate> fecha_calculo;
    private final StringProperty consolidada;

    public NotaDefinitiva() {
        this.id_nota_definitiva = new SimpleIntegerProperty();
        this.id_matricula_detalle = new SimpleIntegerProperty();
        this.nota_definitiva = new SimpleDoubleProperty();
        this.aprobada = new SimpleStringProperty();
        this.fecha_calculo = new SimpleObjectProperty<>();
        this.consolidada = new SimpleStringProperty();
    }

    public int getId_nota_definitiva() { return id_nota_definitiva.get(); }
    public void setId_nota_definitiva(int id_nota_definitiva) { this.id_nota_definitiva.set(id_nota_definitiva); }
    public IntegerProperty id_nota_definitivaProperty() { return id_nota_definitiva; }

    public int getId_matricula_detalle() { return id_matricula_detalle.get(); }
    public void setId_matricula_detalle(int id_matricula_detalle) { this.id_matricula_detalle.set(id_matricula_detalle); }
    public IntegerProperty id_matricula_detalleProperty() { return id_matricula_detalle; }

    public double getNota_definitiva() { return nota_definitiva.get(); }
    public void setNota_definitiva(double nota_definitiva) { this.nota_definitiva.set(nota_definitiva); }
    public DoubleProperty nota_definitivaProperty() { return nota_definitiva; }

    public String getAprobada() { return aprobada.get(); }
    public void setAprobada(String aprobada) { this.aprobada.set(aprobada); }
    public StringProperty aprobadaProperty() { return aprobada; }

    public LocalDate getFecha_calculo() { return fecha_calculo.get(); }
    public void setFecha_calculo(LocalDate fecha_calculo) { this.fecha_calculo.set(fecha_calculo); }
    public ObjectProperty<LocalDate> fecha_calculoProperty() { return fecha_calculo; }

    public String getConsolidada() { return consolidada.get(); }
    public void setConsolidada(String consolidada) { this.consolidada.set(consolidada); }
    public StringProperty consolidadaProperty() { return consolidada; }
}