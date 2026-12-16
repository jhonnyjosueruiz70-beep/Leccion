package ec.edu.espoch.yasuniexplora.Modelo;

public interface CriterioOrdenamiento {
    boolean vaAntes(Recorrido a, Recorrido b);
    String getNombre();
}