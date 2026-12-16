package ec.edu.espoch.yasuniexplora.Modelo;

public class CriterioPorDuracion implements CriterioOrdenamiento {
    @Override
    public boolean vaAntes(Recorrido a, Recorrido b) {
        return a.calcularDuracionTotal() < b.calcularDuracionTotal();
    }

    @Override
    public String getNombre() {
        return "Duracion total";
    }
}