package ec.edu.espoch.yasuniexplora.Modelo;

public class RecorridoRegular extends Recorrido {

    public RecorridoRegular(String codigo, String nombre) {
        super(codigo, nombre);
    }

    @Override
    public double calcularDuracionTotal() {
        return calcularTiempoAjustado();
    }

    @Override
    public String getTipo() {
        return "Regular";
    }
}