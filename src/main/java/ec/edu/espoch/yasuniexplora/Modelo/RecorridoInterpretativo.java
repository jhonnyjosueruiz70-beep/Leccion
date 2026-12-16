package ec.edu.espoch.yasuniexplora.Modelo;

public class RecorridoInterpretativo extends Recorrido {
    private int tiempoActividadesEducativas;

    public RecorridoInterpretativo(String codigo, String nombre, int tiempoActividadesEducativas) {
        super(codigo, nombre);
        this.tiempoActividadesEducativas = tiempoActividadesEducativas;
    }

    public int getTiempoActividadesEducativas() {
        return tiempoActividadesEducativas;
    }

    @Override
    public double calcularDuracionTotal() {
        return calcularTiempoAjustado() + tiempoActividadesEducativas;
    }

    @Override
    public String getTipo() {
        return "Interpretativo";
    }
}