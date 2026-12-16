package ec.edu.espoch.yasuniexplora.Modelo;

public abstract class Recorrido {
    protected String codigo;
    protected String nombre;
    protected Sendero[] senderos = new Sendero[10];
    protected int cantidadSenderos;
    protected double factorDificultad = 1.0;
    protected Guia guiaAsignado;
    protected DispositivoComunicacion dispositivoAsignado;

    public Recorrido(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadSenderos() {
        return cantidadSenderos;
    }

    public Sendero getSendero(int posicion) {
        return senderos[posicion];
    }

    public double getFactorDificultad() {
        return factorDificultad;
    }

    public Guia getGuiaAsignado() {
        return guiaAsignado;
    }

    public DispositivoComunicacion getDispositivoAsignado() {
        return dispositivoAsignado;
    }

    public boolean agregarSendero(Sendero s) {
        if (cantidadSenderos >= 10) {
            return false;
        }
        senderos[cantidadSenderos] = s;
        cantidadSenderos++;
        return true;
    }

    public double calcularDistanciaTotal() {
        double total = 0.0;
        for (int i = 0; i < cantidadSenderos; i++) {
            if (senderos[i].isHabilitado()) {
                total += senderos[i].getLongitudKm();
            }
        }
        return total;
    }

    public double calcularTiempoBase() {
        int total = 0;
        for (int i = 0; i < cantidadSenderos; i++) {
            if (senderos[i].isHabilitado()) {
                total += senderos[i].getTiempoMinutos();
            }
        }
        return total;
    }

    public double calcularTiempoAjustado(double factor) {
        return calcularTiempoBase() * factor;
    }

    public double calcularTiempoAjustado() {
        return calcularTiempoAjustado(factorDificultad);
    }

    public abstract double calcularDuracionTotal();

    public abstract String getTipo();

    public double simularIncremento(double factorActual, double porcentaje) {
        return factorActual * (1.0 + porcentaje / 100.0);
    }

    public void aceptarFactor(double nuevoFactor) {
        this.factorDificultad = nuevoFactor;
    }

    public boolean cerrarSendero(int posicion) {
        if (posicion < 0 || posicion >= cantidadSenderos) {
            return false;
        }
        if (!senderos[posicion].isHabilitado()) {
            return false;
        }
        senderos[posicion].deshabilitar();
        return true;
    }

    public boolean asignarRecursos(Guia g, DispositivoComunicacion d) {
        if (g == null || d == null) {
            return false;
        }
        if (!g.isDisponible() || !d.isDisponible()) {
            return false;
        }
        if (estaAsignado()) {
            return false;
        }
        this.guiaAsignado = g;
        this.dispositivoAsignado = d;
        g.setDisponible(false);
        d.setDisponible(false);
        return true;
    }

    public boolean estaAsignado() {
        return guiaAsignado != null;
    }
}