package ec.edu.espoch.yasuniexplora.DAO;

import ec.edu.espoch.yasuniexplora.Modelo.DispositivoComunicacion;

public interface DispositivoDAO {
    boolean registrar(DispositivoComunicacion dispositivo);
    DispositivoComunicacion[] listar();
    int cantidad();
}