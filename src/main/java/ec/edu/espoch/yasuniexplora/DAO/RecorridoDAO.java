package ec.edu.espoch.yasuniexplora.DAO;

import ec.edu.espoch.yasuniexplora.Modelo.Recorrido;

public interface RecorridoDAO {
    boolean registrar(Recorrido recorrido);
    Recorrido[] listar();
    Recorrido buscarPorCodigo(String codigo);
    int cantidad();
}