package co.edu.uniquindio.universidadbases.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class Usuario {
    private final IntegerProperty id_usuario;
    private final StringProperty username;
    private final StringProperty password_hash;
    private final StringProperty tipo_usuario;
    private final IntegerProperty id_estudiante;
    private final IntegerProperty id_profesor;
    private final ObjectProperty<LocalDate> fecha_creacion;
    private final ObjectProperty<LocalDate> ultimo_acceso;
    private final StringProperty activo;

    public Usuario() {
        this.id_usuario = new SimpleIntegerProperty();
        this.username = new SimpleStringProperty();
        this.password_hash = new SimpleStringProperty();
        this.tipo_usuario = new SimpleStringProperty();
        this.id_estudiante = new SimpleIntegerProperty();
        this.id_profesor = new SimpleIntegerProperty();
        this.fecha_creacion = new SimpleObjectProperty<>();
        this.ultimo_acceso = new SimpleObjectProperty<>();
        this.activo = new SimpleStringProperty();
    }

    public int getId_usuario() { return id_usuario.get(); }
    public void setId_usuario(int id_usuario) { this.id_usuario.set(id_usuario); }
    public IntegerProperty id_usuarioProperty() { return id_usuario; }

    public String getUsername() { return username.get(); }
    public void setUsername(String username) { this.username.set(username); }
    public StringProperty usernameProperty() { return username; }

    public String getPassword_hash() { return password_hash.get(); }
    public void setPassword_hash(String password_hash) { this.password_hash.set(password_hash); }
    public StringProperty password_hashProperty() { return password_hash; }

    public String getTipo_usuario() { return tipo_usuario.get(); }
    public void setTipo_usuario(String tipo_usuario) { this.tipo_usuario.set(tipo_usuario); }
    public StringProperty tipo_usuarioProperty() { return tipo_usuario; }

    public int getId_estudiante() { return id_estudiante.get(); }
    public void setId_estudiante(int id_estudiante) { this.id_estudiante.set(id_estudiante); }
    public IntegerProperty id_estudianteProperty() { return id_estudiante; }

    public int getId_profesor() { return id_profesor.get(); }
    public void setId_profesor(int id_profesor) { this.id_profesor.set(id_profesor); }
    public IntegerProperty id_profesorProperty() { return id_profesor; }

    public LocalDate getFecha_creacion() { return fecha_creacion.get(); }
    public void setFecha_creacion(LocalDate fecha_creacion) { this.fecha_creacion.set(fecha_creacion); }
    public ObjectProperty<LocalDate> fecha_creacionProperty() { return fecha_creacion; }

    public LocalDate getUltimo_acceso() { return ultimo_acceso.get(); }
    public void setUltimo_acceso(LocalDate ultimo_acceso) { this.ultimo_acceso.set(ultimo_acceso); }
    public ObjectProperty<LocalDate> ultimo_accesoProperty() { return ultimo_acceso; }

    public String getActivo() { return activo.get(); }
    public void setActivo(String activo) { this.activo.set(activo); }
    public StringProperty activoProperty() { return activo; }
}

