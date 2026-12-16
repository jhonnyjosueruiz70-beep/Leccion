package ec.edu.espoch.yasuniexplora.Modelo;

public class Sendero {
    private String nombre;
    private int tiempoMinutos;
    private double longitudKm;
    private boolean habilitado;

    public Sendero(String nombre, int tiempoMinutos, double longitudKm) {
        this.nombre = nombre;
        this.tiempoMinutos = tiempoMinutos;
        this.longitudKm = longitudKm;
        this.habilitado = true;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTiempoMinutos() {
        return tiempoMinutos;
    }

    public double getLongitudKm() {
        return longitudKm;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void deshabilitar() {
        this.habilitado = false;
    }
}