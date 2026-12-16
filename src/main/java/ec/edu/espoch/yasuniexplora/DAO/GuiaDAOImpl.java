package ec.edu.espoch.yasuniexplora.DAO;

import ec.edu.espoch.yasuniexplora.Modelo.Guia;

public class GuiaDAOImpl implements GuiaDAO {
    private static final int CAPACIDAD = 10;
    private Guia[] guias = new Guia[CAPACIDAD];
    private int contador = 0;

    @Override
    public boolean registrar(Guia guia) {
        if (contador >= CAPACIDAD) {
            return false;
        }
        guias[contador] = guia;
        contador++;
        return true;
    }

    @Override
    public Guia[] listar() {
        Guia[] lista = new Guia[contador];
        for (int i = 0; i < contador; i++) {
            lista[i] = guias[i];
        }
        return lista;
    }

    @Override
    public int cantidad() {
        return contador;
    }
}