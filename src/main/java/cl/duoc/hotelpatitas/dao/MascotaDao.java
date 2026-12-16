package cl.duoc.hotelpatitas.dao;

import cl.duoc.hotelpatitas.model.Mascota;

import java.util.List;

public interface MascotaDao {
    List<Mascota> listarTodos() throws PersistenciaException;

    void insertar(Mascota mascota) throws PersistenciaException;

    void actualizar(Mascota mascota) throws PersistenciaException;

    void eliminar(String codigo) throws PersistenciaException;
}