package cl.duoc.hotelpatitas.repository;

import cl.duoc.hotelpatitas.dao.DuenoDao;
import cl.duoc.hotelpatitas.dao.DuenoDaoMySQL;
import cl.duoc.hotelpatitas.dao.PersistenciaException;
import cl.duoc.hotelpatitas.model.Dueno;

import java.util.List;

public class DuenoRepository {
    private final DuenoDao duenoDao = new DuenoDaoMySQL();

    public List<Dueno> listarTodos() throws PersistenciaException {
        return duenoDao.listarTodos();
    }

    public void guardar(Dueno dueno) throws PersistenciaException {
        duenoDao.insertar(dueno);
    }
}
