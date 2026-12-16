package cl.duoc.hotelpatitas.repository;

import cl.duoc.hotelpatitas.dao.MascotaDao;
import cl.duoc.hotelpatitas.dao.MascotaDaoMySQL;
import cl.duoc.hotelpatitas.dao.PersistenciaException;
import cl.duoc.hotelpatitas.model.Mascota;

import java.util.List;

public class MascotaRepository {
    private final MascotaDao mascotaDao = new MascotaDaoMySQL ();

    public List<Mascota> listarTodos() throws PersistenciaException {
        return mascotaDao.listarTodos();
    }

    public void guardar(Mascota mascota) throws PersistenciaException {
        mascotaDao.insertar(mascota);
    }

    public void actualizar(Mascota mascota) throws PersistenciaException {
        mascotaDao.actualizar(mascota);
    }

    public void eliminar(String codigo) throws PersistenciaException {
        mascotaDao.eliminar(codigo);
    }
}
