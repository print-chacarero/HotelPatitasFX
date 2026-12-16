package cl.duoc.hotelpatitas.dao;

import cl.duoc.hotelpatitas.database.DatabaseConnection;
import cl.duoc.hotelpatitas.model.Dueno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DuenoDaoMySQL implements DuenoDao {

    @Override
    public List<Dueno> listarTodos() throws PersistenciaException {
        List<Dueno> listaDuenos = new ArrayList<>();

        String sql = "SELECT * FROM dueno ORDER BY nombre_completo";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                listaDuenos.add(new Dueno(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                ));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar los dueños desde la base de datos", e);
        }
        return listaDuenos;
    }

    @Override
    public void insertar(Dueno dueno) throws PersistenciaException {
        String sql = "INSERT INTO dueno(rut, nombre_completo, telefono) VALUES (?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dueno.getRut());
            ps.setString(2, dueno.getNombreCompleto());
            ps.setString(3, dueno.getTelefono());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se registró el dueño");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo registrar el dueño. Revisa que el RUT no esté repetido.", e);
        }
    }
}