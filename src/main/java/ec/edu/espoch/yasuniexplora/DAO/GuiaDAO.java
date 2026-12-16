package ec.edu.espoch.yasuniexplora.DAO;

import ec.edu.espoch.yasuniexplora.Modelo.Guia;

public interface GuiaDAO {
    boolean registrar(Guia guia);
    Guia[] listar();
    int cantidad();
}