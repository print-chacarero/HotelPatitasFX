package cl.duoc.hotelpatitas.dao;

import cl.duoc.hotelpatitas.database.DatabaseConnection;
import cl.duoc.hotelpatitas.model.Conejo;
import cl.duoc.hotelpatitas.model.Dueno;
import cl.duoc.hotelpatitas.model.Gato;
import cl.duoc.hotelpatitas.model.Mascota;
import cl.duoc.hotelpatitas.model.Perro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDaoMySQL implements MascotaDao {

    @Override
    public List<Mascota> listarTodos() throws PersistenciaException {
        List<Mascota> listaMascotas = new ArrayList<>();

        String sql = "SELECT * FROM mascota JOIN dueno ON mascota.rut_dueno = dueno.rut ORDER BY codigo";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int tipo;
            while (rs.next()) {
                Dueno dueno = new Dueno(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );
                tipo = rs.getInt("id_tipo");
                if (tipo == 1) {
                    listaMascotas.add(new Perro(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("edad"),
                            rs.getDouble("peso"),
                            rs.getInt("dias_estadia"),
                            rs.getString("estado"),
                            dueno,
                            rs.getString("tamano"),
                            rs.getBoolean("requiere_paseo")
                    ));
                } else if (tipo == 2) {
                    listaMascotas.add(new Gato(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("edad"),
                            rs.getDouble("peso"),
                            rs.getInt("dias_estadia"),
                            rs.getString("estado"),
                            dueno,
                            rs.getString("tipo_pelaje"),
                            rs.getBoolean("es_interior")
                    ));
                } else if (tipo == 3) {
                    listaMascotas.add(new Conejo(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("edad"),
                            rs.getDouble("peso"),
                            rs.getInt("dias_estadia"),
                            rs.getString("estado"),
                            dueno,
                            rs.getString("tamano_jaula"),
                            rs.getBoolean("requiere_heno")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar las mascotas desde la base de datos", e);
        }
        return listaMascotas;
    }

    @Override
    public void insertar(Mascota mascota) throws PersistenciaException {
        String sql = "";
        if (mascota instanceof Perro) {
            sql = "INSERT INTO mascota(codigo, nombre, edad, peso, dias_estadia, estado, rut_dueno, tamano, requiere_paseo, id_tipo) VALUES (?,?,?,?,?,?,?,?,?,1)";
        } else if (mascota instanceof Gato) {
            sql = "INSERT INTO mascota(codigo, nombre, edad, peso, dias_estadia, estado, rut_dueno, tipo_pelaje, es_interior, id_tipo) VALUES (?,?,?,?,?,?,?,?,?,2)";
        } else if (mascota instanceof Conejo) {
            sql = "INSERT INTO mascota(codigo, nombre, edad, peso, dias_estadia, estado, rut_dueno, tamano_jaula, requiere_heno, id_tipo) VALUES (?,?,?,?,?,?,?,?,?,3)";
        }
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mascota.getCodigo());
            ps.setString(2, mascota.getNombre());
            ps.setInt(3, mascota.getEdad());
            ps.setDouble(4, mascota.getPeso());
            ps.setInt(5, mascota.getDiasEstadia());
            ps.setString(6, mascota.getEstado());
            ps.setString(7, mascota.getDueno().getRut());
            if (mascota instanceof Perro) {
                Perro perro = (Perro) mascota;
                ps.setString(8, perro.getTamano());
                ps.setBoolean(9, perro.isRequierePaseo());
            } else if (mascota instanceof Gato) {
                Gato gato = (Gato) mascota;
                ps.setString(8, gato.getTipoPelaje());
                ps.setBoolean(9, gato.isEsInterior());
            } else if (mascota instanceof Conejo) {
                Conejo conejo = (Conejo) mascota;
                ps.setString(8, conejo.getTamanoJaula());
                ps.setBoolean(9, conejo.isRequiereHeno());
            }
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se registró la mascota");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo registrar la mascota. Revisa que el código no esté repetido.", e);
        }
    }

    @Override
    public void actualizar(Mascota mascota) throws PersistenciaException {
        String sql = "";
        if (mascota instanceof Perro) {
            sql = "UPDATE mascota SET nombre=?, edad=?, peso=?, dias_estadia=?, estado=?, rut_dueno=?, tamano=?, requiere_paseo=? WHERE codigo=?";
        } else if (mascota instanceof Gato) {
            sql = "UPDATE mascota SET nombre=?, edad=?, peso=?, dias_estadia=?, estado=?, rut_dueno=?, tipo_pelaje=?, es_interior=? WHERE codigo=?";
        } else if (mascota instanceof Conejo) {
            sql = "UPDATE mascota SET nombre=?, edad=?, peso=?, dias_estadia=?, estado=?, rut_dueno=?, tamano_jaula=?, requiere_heno=? WHERE codigo=?";
        }
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, mascota.getNombre());
            ps.setInt(2, mascota.getEdad());
            ps.setDouble(3, mascota.getPeso());
            ps.setInt(4, mascota.getDiasEstadia());
            ps.setString(5, mascota.getEstado());
            ps.setString(6, mascota.getDueno().getRut());
            if (mascota instanceof Perro) {
                Perro perro = (Perro) mascota;
                ps.setString(7, perro.getTamano());
                ps.setBoolean(8, perro.isRequierePaseo());
            } else if (mascota instanceof Gato) {
                Gato gato = (Gato) mascota;
                ps.setString(7, gato.getTipoPelaje());
                ps.setBoolean(8, gato.isEsInterior());
            } else if (mascota instanceof Conejo) {
                Conejo conejo = (Conejo) mascota;
                ps.setString(7, conejo.getTamanoJaula());
                ps.setBoolean(8, conejo.isRequiereHeno());
            }
            ps.setString(9, mascota.getCodigo());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No existe una mascota con el código " + mascota.getCodigo());
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar la mascota", e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM mascota WHERE codigo=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No existe una mascota con el código " + codigo);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar la mascota", e);
        }
    }
}