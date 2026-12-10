package cl.duoc.barcelona.dao;

import cl.duoc.barcelona.model.Refuerzo;
import cl.duoc.barcelona.model.VentanaMercado;
import java.util.List;

public interface IRefuerzoDAO {
    boolean insertar(Refuerzo refuerzo) throws Exception;
    List<Refuerzo> listarTodos() throws Exception;
    boolean actualizar(Refuerzo refuerzo) throws Exception;
    boolean eliminar(String codigo) throws Exception;
    List<VentanaMercado> listarVentanas() throws Exception;
}
