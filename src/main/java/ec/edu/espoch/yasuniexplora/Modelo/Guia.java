package ec.edu.espoch.yasuniexplora.Modelo;

public class Guia {
    private String cedula;
    private String nombre;
    private boolean disponible;

    public Guia(String cedula, String nombre) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.disponible = true;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}