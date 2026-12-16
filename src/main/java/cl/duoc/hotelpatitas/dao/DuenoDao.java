package cl.duoc.hotelpatitas.dao;

import cl.duoc.hotelpatitas.model.Dueno;

import java.util.List;

public interface DuenoDao {
    List<Dueno> listarTodos() throws PersistenciaException;

    void insertar(Dueno dueno) throws PersistenciaException;
}
