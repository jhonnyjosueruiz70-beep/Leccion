package ec.edu.espoch.yasuniexplora.Modelo;

public class CriterioPorDistancia implements CriterioOrdenamiento {
    @Override
    public boolean vaAntes(Recorrido a, Recorrido b) {
        return a.calcularDistanciaTotal() < b.calcularDistanciaTotal();
    }

    @Override
    public String getNombre() {
        return "Distancia";
    }
}