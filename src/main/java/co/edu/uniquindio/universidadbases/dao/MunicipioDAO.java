package co.edu.uniquindio.universidadbases.dao;

import co.edu.uniquindio.universidadbases.connection.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MunicipioDAO {

    public void listarMunicipios() {
        String sql = "SELECT * FROM municipio";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(rs.getString("nombre_municipio"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

