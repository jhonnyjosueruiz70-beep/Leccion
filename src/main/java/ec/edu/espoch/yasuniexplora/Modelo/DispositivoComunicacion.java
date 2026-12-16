package ec.edu.espoch.yasuniexplora.Modelo;

public class DispositivoComunicacion {
    private String codigo;
    private String descripcion;
    private boolean disponible;

    public DispositivoComunicacion(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.disponible = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}