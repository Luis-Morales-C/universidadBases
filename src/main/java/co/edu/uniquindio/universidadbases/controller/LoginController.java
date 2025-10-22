package co.edu.uniquindio.universidadbases.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import co.edu.uniquindio.universidadbases.connection.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField txt_username;

    @FXML
    private PasswordField txt_password;

    @FXML
    private ComboBox<String> cmb_tipo_usuario;

    @FXML
    private Label lbl_error;

    @FXML
    private Button btn_login;

    @FXML
    public void initialize() {
        // Llenar el combo con los tipos de usuario del sistema
        cmb_tipo_usuario.getItems().addAll("ADMINISTRADOR", "DOCENTE", "ESTUDIANTE", "COORDINADOR");
    }

    @FXML
    private void handleLogin() {
        lbl_error.setVisible(false);

        String username = txt_username.getText().trim();
        String password = txt_password.getText().trim();
        String tipo = cmb_tipo_usuario.getValue();

        if (username.isEmpty() || password.isEmpty() || tipo == null) {
            showError("Por favor complete todos los campos.");
            return;
        }

        String sql = "SELECT username, tipo_usuario, activo FROM usuario " +
                "WHERE username = ? AND password_hash = ? AND tipo_usuario = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, tipo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String estado = rs.getString("activo");
                if (estado.equalsIgnoreCase("S")) {
                    // Si el usuario está activo, abrir siguiente pantalla
                    System.out.println("✅ Login exitoso: " + tipo + " " + username);
                    // Aquí puedes cargar el menú principal con FXMLLoader
                } else {
                    showError("Cuenta inactiva. Contacte al administrador.");
                }
            } else {
                showError("Credenciales incorrectas.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            showError("Error al conectar con la base de datos.");
        }
    }

    @FXML
    private void handleCancel() {
        txt_username.clear();
        txt_password.clear();
        cmb_tipo_usuario.setValue(null);
        lbl_error.setVisible(false);
    }

    private void showError(String message) {
        lbl_error.setText(message);
        lbl_error.setVisible(true);
    }
}
