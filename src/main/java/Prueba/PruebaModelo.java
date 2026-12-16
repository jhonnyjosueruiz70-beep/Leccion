package Prueba;

import ec.edu.espoch.yasuniexplora.DAO.DispositivoDAO;
import ec.edu.espoch.yasuniexplora.DAO.DispositivoDAOImpl;
import ec.edu.espoch.yasuniexplora.DAO.GuiaDAO;
import ec.edu.espoch.yasuniexplora.DAO.GuiaDAOImpl;
import ec.edu.espoch.yasuniexplora.DAO.RecorridoDAO;
import ec.edu.espoch.yasuniexplora.DAO.RecorridoDAOImpl;
import ec.edu.espoch.yasuniexplora.Modelo.CriterioPorDistancia;
import ec.edu.espoch.yasuniexplora.Modelo.CriterioPorDuracion;
import ec.edu.espoch.yasuniexplora.Modelo.DispositivoComunicacion;
import ec.edu.espoch.yasuniexplora.Modelo.Guia;
import ec.edu.espoch.yasuniexplora.Modelo.PlanificadorRecorridos;
import ec.edu.espoch.yasuniexplora.Modelo.Recorrido;
import ec.edu.espoch.yasuniexplora.Modelo.RecorridoRegular;
import ec.edu.espoch.yasuniexplora.Modelo.RecorridoInterpretativo;
import ec.edu.espoch.yasuniexplora.Modelo.Sendero;

public class PruebaModelo {
    public static void main(String[] args) {
        RecorridoDAO recorridoDAO = new RecorridoDAOImpl();
        GuiaDAO guiaDAO = new GuiaDAOImpl();
        DispositivoDAO dispositivoDAO = new DispositivoDAOImpl();

        guiaDAO.registrar(new Guia("1234567890", "Juan Pérez"));
        guiaDAO.registrar(new Guia("0987654321", "María López"));
        guiaDAO.registrar(new Guia("1122334455", "Carlos Ruiz"));

        dispositivoDAO.registrar(new DispositivoComunicacion("DC-01", "Radio portátil UHF"));
        dispositivoDAO.registrar(new DispositivoComunicacion("DC-02", "Teléfono satelital"));
        dispositivoDAO.registrar(new DispositivoComunicacion("DC-03", "GPS de mano"));

        Recorrido r1 = new RecorridoRegular("R01", "Selva Baja");
        r1.agregarSendero(new Sendero("Laguna Añangu", 90, 4.5));
        r1.agregarSendero(new Sendero("Mirador Torre", 60, 2.0));
        r1.agregarSendero(new Sendero("Orilla del Napo", 45, 3.0));
        recorridoDAO.registrar(r1);

        Recorrido r2 = new RecorridoInterpretativo("I01", "Ruta Kichwa", 40);
        r2.agregarSendero(new Sendero("Comunidad Sani", 120, 6.0));
        r2.agregarSendero(new Sendero("Plantas Medicinales", 50, 1.5));
        recorridoDAO.registrar(r2);

        Recorrido r3 = new RecorridoRegular("R02", "Caminata Corta");
        r3.agregarSendero(new Sendero("Sendero Colibrí", 30, 1.2));
        recorridoDAO.registrar(r3);

        System.out.println("=== Recorridos registrados ===");
        Recorrido[] lista = recorridoDAO.listar();
        for (int i = 0; i < lista.length; i++) {
            Recorrido r = lista[i];
            System.out.println(r.getCodigo() + " " + r.getNombre() + " Tipo=" + r.getTipo()
                    + " Distancia=" + String.format("%.2f", r.calcularDistanciaTotal())
                    + " TiempoBase=" + (int) r.calcularTiempoBase()
                    + " Duracion=" + String.format("%.2f", r.calcularDuracionTotal()));
        }
        System.out.println("\n=== Asignación aceptada ===");
        boolean ok1 = r1.asignarRecursos(guiaDAO.listar()[0], dispositivoDAO.listar()[0]);
        System.out.println("R01 asignada: " + (ok1 ? "ACEPTADA" : "RECHAZADA"));

        System.out.println("\n=== Asignación rechazada (recursos ya no disponibles) ===");
        boolean ok2 = r2.asignarRecursos(guiaDAO.listar()[0], dispositivoDAO.listar()[0]);
        System.out.println("R02 con recursos ocupados: " + (ok2 ? "ACEPTADA" : "RECHAZADA"));

        Guia g = guiaDAO.listar()[0];
        DispositivoComunicacion d = dispositivoDAO.listar()[0];
        System.out.println("Guía disponible después del rechazo: " + g.isDisponible());
        System.out.println("Dispositivo disponible después del rechazo: " + d.isDisponible());

        System.out.println("\n=== Ordenamiento por distancia ===");
        PlanificadorRecorridos planificador = new PlanificadorRecorridos();
        planificador.setCriterio(new CriterioPorDistancia());
        Recorrido[] porDistancia = planificador.ordenar(recorridoDAO.listar());
        for (int i = 0; i < porDistancia.length; i++) {
            System.out.println((i + 1) + ". " + porDistancia[i].getCodigo() + " - " + porDistancia[i].getNombre()
                    + " d=" + String.format("%.2f", porDistancia[i].calcularDistanciaTotal()));
        }

        System.out.println("\n=== Ordenamiento por duración total ===");
        planificador.setCriterio(new CriterioPorDuracion());
        Recorrido[] porDuracion = planificador.ordenar(recorridoDAO.listar());
        for (int i = 0; i < porDuracion.length; i++) {
            System.out.println((i + 1) + ". " + porDuracion[i].getCodigo() + " - " + porDuracion[i].getNombre()
                    + " dur=" + String.format("%.2f", porDuracion[i].calcularDuracionTotal()));
        }

        System.out.println("\n=== Simulación de dificultad (sin modificar) ===");
        Recorrido r = recorridoDAO.listar()[0];
        double factorActual = r.getFactorDificultad();
        double nuevo = r.simularIncremento(factorActual, 50.0);
        System.out.println("R01 factor actual=" + String.format("%.2f", factorActual)
                + " nuevo=" + String.format("%.2f", nuevo)
                + " tiempo ajustado=" + String.format("%.2f", r.calcularTiempoAjustado(nuevo)));
        System.out.println("Factor de R01 tras simular: " + String.format("%.2f", r.getFactorDificultad()) + " (no debe cambiar)");

        System.out.println("\n=== Aceptar factor simulado ===");
        r.aceptarFactor(nuevo);
        System.out.println("Factor de R01 tras aceptar: " + String.format("%.2f", r.getFactorDificultad()));

        System.out.println("\n=== Cierre de sendero ===");
        boolean cerrado = false;
        for (int i = 0; i < r.getCantidadSenderos(); i++) {
            if (r.getSendero(i).getNombre().equals("Mirador Torre")) {
                cerrado = r.cerrarSendero(i);
                break;
            }
        }
        System.out.println("Sendero cerrado: " + cerrado);
        System.out.println("Distancia R01 tras cierre: " + String.format("%.2f", r.calcularDistanciaTotal()));
        System.out.println("Duración R01 tras cierre: " + String.format("%.2f", r.calcularDuracionTotal()));
    }
}