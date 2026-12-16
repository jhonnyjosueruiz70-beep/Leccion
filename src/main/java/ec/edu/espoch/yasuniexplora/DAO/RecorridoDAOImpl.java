package ec.edu.espoch.yasuniexplora.DAO;

import ec.edu.espoch.yasuniexplora.Modelo.Recorrido;

public class RecorridoDAOImpl implements RecorridoDAO {
    private static final int CAPACIDAD = 20;
    private Recorrido[] recorridos = new Recorrido[CAPACIDAD];
    private int contador = 0;

    @Override
    public boolean registrar(Recorrido recorrido) {
        for (int i = 0; i < contador; i++) {
            if (recorridos[i].getCodigo().equals(recorrido.getCodigo())) {
                return false;
            }
        }
        if (contador >= CAPACIDAD) {
            return false;
        }
        recorridos[contador] = recorrido;
        contador++;
        return true;
    }

    @Override
    public Recorrido[] listar() {
        Recorrido[] lista = new Recorrido[contador];
        for (int i = 0; i < contador; i++) {
            lista[i] = recorridos[i];
        }
        return lista;
    }

    @Override
    public Recorrido buscarPorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (recorridos[i].getCodigo().equals(codigo)) {
                return recorridos[i];
            }
        }
        return null;
    }

    @Override
    public int cantidad() {
        return contador;
    }
}