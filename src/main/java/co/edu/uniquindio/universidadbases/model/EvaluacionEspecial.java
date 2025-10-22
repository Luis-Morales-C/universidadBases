package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class EvaluacionEspecial {
    private final IntegerProperty id_evaluacion_especial;
    private final IntegerProperty id_matricula_detalle;
    private final IntegerProperty id_tipo_evaluacion;
    private final ObjectProperty<LocalDate> fecha_examen;
    private final DoubleProperty costo;
    private final StringProperty pagado;
    private final ObjectProperty<LocalDate> fecha_pago;
    private final DoubleProperty nota_obtenida;
    private final ObjectProperty<LocalDate> fecha_registro_nota;
    private final StringProperty observaciones;

    public EvaluacionEspecial() {
        this.id_evaluacion_especial = new SimpleIntegerProperty();
        this.id_matricula_detalle = new SimpleIntegerProperty();
        this.id_tipo_evaluacion = new SimpleIntegerProperty();
        this.fecha_examen = new SimpleObjectProperty<>();
        this.costo = new SimpleDoubleProperty();
        this.pagado = new SimpleStringProperty();
        this.fecha_pago = new SimpleObjectProperty<>();
        this.nota_obtenida = new SimpleDoubleProperty();
        this.fecha_registro_nota = new SimpleObjectProperty<>();
        this.observaciones = new SimpleStringProperty();
    }

    public int getId_evaluacion_especial() { return id_evaluacion_especial.get(); }
    public void setId_evaluacion_especial(int id_evaluacion_especial) { this.id_evaluacion_especial.set(id_evaluacion_especial); }
    public IntegerProperty id_evaluacion_especialProperty() { return id_evaluacion_especial; }

    public int getId_matricula_detalle() { return id_matricula_detalle.get(); }
    public void setId_matricula_detalle(int id_matricula_detalle) { this.id_matricula_detalle.set(id_matricula_detalle); }
    public IntegerProperty id_matricula_detalleProperty() { return id_matricula_detalle; }

    public int getId_tipo_evaluacion() { return id_tipo_evaluacion.get(); }
    public void setId_tipo_evaluacion(int id_tipo_evaluacion) { this.id_tipo_evaluacion.set(id_tipo_evaluacion); }
    public IntegerProperty id_tipo_evaluacionProperty() { return id_tipo_evaluacion; }

    public LocalDate getFecha_examen() { return fecha_examen.get(); }
    public void setFecha_examen(LocalDate fecha_examen) { this.fecha_examen.set(fecha_examen); }
    public ObjectProperty<LocalDate> fecha_examenProperty() { return fecha_examen; }

    public double getCosto() { return costo.get(); }
    public void setCosto(double costo) { this.costo.set(costo); }
    public DoubleProperty costoProperty() { return costo; }

    public String getPagado() { return pagado.get(); }
    public void setPagado(String pagado) { this.pagado.set(pagado); }
    public StringProperty pagadoProperty() { return pagado; }

    public LocalDate getFecha_pago() { return fecha_pago.get(); }
    public void setFecha_pago(LocalDate fecha_pago) { this.fecha_pago.set(fecha_pago); }
    public ObjectProperty<LocalDate> fecha_pagoProperty() { return fecha_pago; }

    public double getNota_obtenida() { return nota_obtenida.get(); }
    public void setNota_obtenida(double nota_obtenida) { this.nota_obtenida.set(nota_obtenida); }
    public DoubleProperty nota_obtenidaProperty() { return nota_obtenida; }

    public LocalDate getFecha_registro_nota() { return fecha_registro_nota.get(); }
    public void setFecha_registro_nota(LocalDate fecha_registro_nota) { this.fecha_registro_nota.set(fecha_registro_nota); }
    public ObjectProperty<LocalDate> fecha_registro_notaProperty() { return fecha_registro_nota; }

    public String getObservaciones() { return observaciones.get(); }
    public void setObservaciones(String observaciones) { this.observaciones.set(observaciones); }
    public StringProperty observacionesProperty() { return observaciones;
    }
}
