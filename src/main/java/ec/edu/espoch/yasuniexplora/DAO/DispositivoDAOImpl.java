package ec.edu.espoch.yasuniexplora.DAO;

import ec.edu.espoch.yasuniexplora.Modelo.DispositivoComunicacion;

public class DispositivoDAOImpl implements DispositivoDAO {
    private static final int CAPACIDAD = 10;
    private DispositivoComunicacion[] dispositivos = new DispositivoComunicacion[CAPACIDAD];
    private int contador = 0;

    @Override
    public boolean registrar(DispositivoComunicacion dispositivo) {
        if (contador >= CAPACIDAD) {
            return false;
        }
        dispositivos[contador] = dispositivo;
        contador++;
        return true;
    }

    @Override
    public DispositivoComunicacion[] listar() {
        DispositivoComunicacion[] lista = new DispositivoComunicacion[contador];
        for (int i = 0; i < contador; i++) {
            lista[i] = dispositivos[i];
        }
        return lista;
    }

    @Override
    public int cantidad() {
        return contador;
    }
}