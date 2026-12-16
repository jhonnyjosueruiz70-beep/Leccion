package ec.edu.espoch.yasuniexplora.Modelo;

public class PlanificadorRecorridos {
    private CriterioOrdenamiento criterio;

    public void setCriterio(CriterioOrdenamiento criterio) {
        this.criterio = criterio;
    }

    public CriterioOrdenamiento getCriterio() {
        return criterio;
    }

    public Recorrido[] ordenar(Recorrido[] recorridos) {
        int n = recorridos.length;
        Recorrido[] copia = new Recorrido[n];
        for (int i = 0; i < n; i++) {
            copia[i] = recorridos[i];
        }
        if (criterio == null) {
            return copia;
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (!criterio.vaAntes(copia[j], copia[j + 1])) {
                    Recorrido aux = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = aux;
                }
            }
        }
        return copia;
    }
}