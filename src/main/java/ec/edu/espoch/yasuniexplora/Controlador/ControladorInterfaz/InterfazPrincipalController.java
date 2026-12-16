package ec.edu.espoch.yasuniexplora.Controlador.ControladorInterfaz;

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
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class InterfazPrincipalController implements Initializable {

    @FXML private TextField campoCodigo;
    @FXML private TextField campoNombre;
    @FXML private TextField campoMinutosEducativos;
    @FXML private ComboBox<String> comboTipo;
    @FXML private Button btnRegistrar;
    @FXML private Button btnLimpiar;

    @FXML private ComboBox<String> comboRecorrido;
    @FXML private TextField campoNombreSendero;
    @FXML private TextField campoMinutosSendero;
    @FXML private TextField campoKmSendero;
    @FXML private Button btnAgregarSendero;

    @FXML private ComboBox<String> comboSendero;
    @FXML private Button btnCerrarSendero;

    @FXML private TextField campoPorcentaje;
    @FXML private Button btnSimular;
    @FXML private Label etiquetaFactorSimulado;
    @FXML private Button btnAceptar;
    @FXML private Button btnDescartar;

    @FXML private ComboBox<String> comboGuia;
    @FXML private ComboBox<String> comboDispositivo;
    @FXML private Button btnAsignar;

    @FXML private ComboBox<String> comboCriterio;
    @FXML private Button btnOrdenar;

    @FXML private TextArea areaRecorridos;
    @FXML private Label etiquetaEstado;

    private RecorridoDAO recorridoDAO;
    private GuiaDAO guiaDAO;
    private DispositivoDAO dispositivoDAO;
    private PlanificadorRecorridos planificador;
    private double factorSimulado = -1.0;
    private boolean haySimulacion = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        recorridoDAO = new RecorridoDAOImpl();
        guiaDAO = new GuiaDAOImpl();
        dispositivoDAO = new DispositivoDAOImpl();
        planificador = new PlanificadorRecorridos();

        btnAceptar.setDisable(true);
        btnDescartar.setDisable(true);
        campoMinutosEducativos.setDisable(true);

        llenarComboTipo();
        llenarComboRecorrido();
        llenarComboGuia();
        llenarComboDispositivo();
        llenarComboCriterio();

        comboRecorrido.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                llenarComboSenderos();
            }
        });

        comboTipo.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                boolean interpretativo = "Interpretativo".equals(comboTipo.getValue());
                campoMinutosEducativos.setDisable(!interpretativo);
                if (!interpretativo) {
                    campoMinutosEducativos.setText("");
                }
            }
        });

        cargarDatosEjemplo();
        actualizarVista();
    }

    private void mostrarEstado(String texto, String clase) {
        etiquetaEstado.setText(texto);
        etiquetaEstado.getStyleClass().remove("estado-neutro");
        etiquetaEstado.getStyleClass().remove("estado-exito");
        etiquetaEstado.getStyleClass().remove("estado-error");
        etiquetaEstado.getStyleClass().add(clase);
    }

    private void cargarDatosEjemplo() {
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
    }
    private void llenarComboTipo() {
        comboTipo.getItems().clear();
        comboTipo.getItems().add("Regular");
        comboTipo.getItems().add("Interpretativo");
        comboTipo.getSelectionModel().select(0);
    }

    private void llenarComboRecorrido() {
        comboRecorrido.getItems().clear();
        Recorrido[] lista = recorridoDAO.listar();
        for (int i = 0; i < lista.length; i++) {
            comboRecorrido.getItems().add(lista[i].getCodigo() + " - " + lista[i].getNombre());
        }
        if (lista.length > 0) {
            comboRecorrido.getSelectionModel().select(0);
        }
        llenarComboSenderos();
    }

    private void llenarComboSenderos() {
        comboSendero.getItems().clear();
        int idx = comboRecorrido.getSelectionModel().getSelectedIndex();
        if (idx >= 0) {
            Recorrido r = recorridoDAO.listar()[idx];
            for (int i = 0; i < r.getCantidadSenderos(); i++) {
                Sendero s = r.getSendero(i);
                comboSendero.getItems().add((i + 1) + ". " + s.getNombre() + " (" + (s.isHabilitado() ? "HABILITADO" : "CERRADO") + ")");
            }
        }
    }

    private void llenarComboGuia() {
        comboGuia.getItems().clear();
        Guia[] lista = guiaDAO.listar();
        for (int i = 0; i < lista.length; i++) {
            Guia g = lista[i];
            comboGuia.getItems().add(g.getCedula() + " - " + g.getNombre() + " (" + (g.isDisponible() ? "Disponible" : "No disponible") + ")");
        }
        if (lista.length > 0) {
            comboGuia.getSelectionModel().select(0);
        }
    }

    private void llenarComboDispositivo() {
        comboDispositivo.getItems().clear();
        DispositivoComunicacion[] lista = dispositivoDAO.listar();
        for (int i = 0; i < lista.length; i++) {
            DispositivoComunicacion d = lista[i];
            comboDispositivo.getItems().add(d.getCodigo() + " - " + d.getDescripcion() + " (" + (d.isDisponible() ? "Disponible" : "No disponible") + ")");
        }
        if (lista.length > 0) {
            comboDispositivo.getSelectionModel().select(0);
        }
    }

    private void llenarComboCriterio() {
        comboCriterio.getItems().clear();
        comboCriterio.getItems().add("Menor a mayor distancia");
        comboCriterio.getItems().add("Menor a mayor duración total");
        comboCriterio.getSelectionModel().select(0);
    }
    private Recorrido obtenerRecorridoSeleccionado() {
        int idx = comboRecorrido.getSelectionModel().getSelectedIndex();
        if (idx < 0) {
            return null;
        }
        return recorridoDAO.listar()[idx];
    }

    private void limpiarRegistro() {
        campoCodigo.setText("");
        campoNombre.setText("");
        campoMinutosEducativos.setText("");
        comboTipo.getSelectionModel().select(0);
    }

    @FXML
    private void onRegistrarRecorrido(ActionEvent event) {
        try {
            String codigo = campoCodigo.getText().trim();
            String nombre = campoNombre.getText().trim();
            if (codigo.isEmpty() || nombre.isEmpty()) {
                mostrarEstado("Error: código y nombre son obligatorios.", "estado-error");
                return;
            }
            String tipo = comboTipo.getValue();
            if (tipo == null) {
                mostrarEstado("Error: seleccione el tipo de recorrido.", "estado-error");
                return;
            }
            int minutosEdu = 0;
            if ("Interpretativo".equals(tipo)) {
                String txt = campoMinutosEducativos.getText().trim();
                if (txt.isEmpty()) {
                    mostrarEstado("Error: ingrese los minutos educativos.", "estado-error");
                    return;
                }
                minutosEdu = Integer.parseInt(txt);
                if (minutosEdu <= 0) {
                    mostrarEstado("Error: los minutos educativos deben ser mayor a cero.", "estado-error");
                    return;
                }
            }
            Recorrido nuevo;
            if ("Regular".equals(tipo)) {
                nuevo = new RecorridoRegular(codigo, nombre);
            } else {
                nuevo = new RecorridoInterpretativo(codigo, nombre, minutosEdu);
            }
            if (!recorridoDAO.registrar(nuevo)) {
                mostrarEstado("Error: código repetido o arreglo de recorridos lleno.", "estado-error");
                return;
            }
            mostrarEstado("Recorrido registrado correctamente.", "estado-exito");
            limpiarRegistro();
            llenarComboRecorrido();
            actualizarVista();
        } catch (NumberFormatException e) {
            mostrarEstado("Error: número inválido.", "estado-error");
        }
    }

    @FXML
    private void onLimpiar(ActionEvent event) {
        limpiarRegistro();
        mostrarEstado("Campos de registro limpiados.", "estado-neutro");
    }

    @FXML
    private void onAgregarSendero(ActionEvent event) {
        try {
            Recorrido r = obtenerRecorridoSeleccionado();
            if (r == null) {
                mostrarEstado("Error: seleccione un recorrido.", "estado-error");
                return;
            }
            String nombre = campoNombreSendero.getText().trim();
            if (nombre.isEmpty()) {
                mostrarEstado("Error: nombre del sendero obligatorio.", "estado-error");
                return;
            }
            String txtMin = campoMinutosSendero.getText().trim();
            String txtKm = campoKmSendero.getText().trim();
            if (txtMin.isEmpty() || txtKm.isEmpty()) {
                mostrarEstado("Error: tiempo y longitud son obligatorios.", "estado-error");
                return;
            }
            int minutos = Integer.parseInt(txtMin);
            double km = Double.parseDouble(txtKm);
            if (minutos <= 0) {
                mostrarEstado("Error: el tiempo debe ser mayor a cero.", "estado-error");
                return;
            }
            if (km <= 0) {
                mostrarEstado("Error: la longitud debe ser mayor a cero.", "estado-error");
                return;
            }
            Sendero s = new Sendero(nombre, minutos, km);
            if (!r.agregarSendero(s)) {
                mostrarEstado("Error: el recorrido tiene el máximo de senderos (10).", "estado-error");
                return;
            }
            mostrarEstado("Sendero agregado correctamente.", "estado-exito");
            campoNombreSendero.setText("");
            campoMinutosSendero.setText("");
            campoKmSendero.setText("");
            llenarComboSenderos();
            actualizarVista();
        } catch (NumberFormatException e) {
            mostrarEstado("Error: número inválido en tiempo o longitud.", "estado-error");
        }
    }
    @FXML
    private void onCerrarSendero(ActionEvent event) {
        Recorrido r = obtenerRecorridoSeleccionado();
        if (r == null) {
            mostrarEstado("Error: seleccione un recorrido.", "estado-error");
            return;
        }
        int idx = comboSendero.getSelectionModel().getSelectedIndex();
        if (idx < 0) {
            mostrarEstado("Error: seleccione un sendero.", "estado-error");
            return;
        }
        if (!r.cerrarSendero(idx)) {
            mostrarEstado("Error: no se pudo cerrar el sendero (posición inválida o ya cerrado).", "estado-error");
            return;
        }
        mostrarEstado("Sendero cerrado correctamente.", "estado-exito");
        llenarComboSenderos();
        actualizarVista();
    }

    @FXML
    private void onSimular(ActionEvent event) {
        try {
            Recorrido r = obtenerRecorridoSeleccionado();
            if (r == null) {
                mostrarEstado("Error: seleccione un recorrido.", "estado-error");
                return;
            }
            String txt = campoPorcentaje.getText().trim();
            if (txt.isEmpty()) {
                mostrarEstado("Error: ingrese el porcentaje de incremento.", "estado-error");
                return;
            }
            double porcentaje = Double.parseDouble(txt);
            if (porcentaje < 0) {
                mostrarEstado("Error: el porcentaje no puede ser negativo.", "estado-error");
                return;
            }
            double actual = r.getFactorDificultad();
            double nuevo = r.simularIncremento(actual, porcentaje);
            double tiempoAjustado = r.calcularTiempoAjustado(nuevo);
            etiquetaFactorSimulado.setText(String.format("Factor actual: %.2f%nNuevo factor simulado: %.2f%nTiempo de caminata ajustado: %.2f min", actual, nuevo, tiempoAjustado));
            factorSimulado = nuevo;
            haySimulacion = true;
            btnAceptar.setDisable(false);
            btnDescartar.setDisable(false);
            mostrarEstado("Simulación realizada. Puede aceptar o descartar.", "estado-neutro");
        } catch (NumberFormatException e) {
            mostrarEstado("Error: porcentaje inválido.", "estado-error");
        }
    }

    @FXML
    private void onAceptarFactor(ActionEvent event) {
        if (!haySimulacion) {
            return;
        }
        Recorrido r = obtenerRecorridoSeleccionado();
        if (r == null) {
            return;
        }
        r.aceptarFactor(factorSimulado);
        haySimulacion = false;
        btnAceptar.setDisable(true);
        btnDescartar.setDisable(true);
        etiquetaFactorSimulado.setText("");
        mostrarEstado("Factor de dificultad aceptado y aplicado.", "estado-exito");
        actualizarVista();
    }
    @FXML
    private void onDescartarFactor(ActionEvent event) {
        haySimulacion = false;
        btnAceptar.setDisable(true);
        btnDescartar.setDisable(true);
        etiquetaFactorSimulado.setText("");
        mostrarEstado("Simulación descartada.", "estado-neutro");
    }

    @FXML
    private void onAsignarRecursos(ActionEvent event) {
        Recorrido r = obtenerRecorridoSeleccionado();
        if (r == null) {
            mostrarEstado("Error: seleccione un recorrido.", "estado-error");
            return;
        }
        int idxGuia = comboGuia.getSelectionModel().getSelectedIndex();
        int idxDisp = comboDispositivo.getSelectionModel().getSelectedIndex();
        if (idxGuia < 0 || idxDisp < 0) {
            mostrarEstado("Error: seleccione guía y dispositivo.", "estado-error");
            return;
        }
        Guia[] guias = guiaDAO.listar();
        DispositivoComunicacion[] dispositivos = dispositivoDAO.listar();
        Guia g = guias[idxGuia];
        DispositivoComunicacion d = dispositivos[idxDisp];

        if (r.estaAsignado()) {
            mostrarEstado("ASIGNACIÓN RECHAZADA: el recorrido ya tiene recursos asignados.", "estado-error");
            return;
        }
        if (!g.isDisponible()) {
            mostrarEstado("ASIGNACIÓN RECHAZADA: el guía no está disponible.", "estado-error");
            return;
        }
        if (!d.isDisponible()) {
            mostrarEstado("ASIGNACIÓN RECHAZADA: el dispositivo no está disponible.", "estado-error");
            return;
        }

        boolean ok = r.asignarRecursos(g, d);
        if (ok) {
            mostrarEstado("ASIGNACIÓN ACEPTADA", "estado-exito");
            llenarComboGuia();
            llenarComboDispositivo();
            actualizarVista();
        } else {
            mostrarEstado("ASIGNACIÓN RECHAZADA: no se pudieron asignar los recursos.", "estado-error");
        }
    }

    @FXML
    private void onOrdenar(ActionEvent event) {
        String criterio = comboCriterio.getValue();
        if ("Menor a mayor distancia".equals(criterio)) {
            planificador.setCriterio(new CriterioPorDistancia());
        } else {
            planificador.setCriterio(new CriterioPorDuracion());
        }
        Recorrido[] ordenados = planificador.ordenar(recorridoDAO.listar());
        StringBuilder sb = new StringBuilder();
        sb.append("Ordenamiento por ").append(planificador.getCriterio().getNombre()).append(":\n\n");
        for (int i = 0; i < ordenados.length; i++) {
            Recorrido rec = ordenados[i];
            sb.append(String.format("%d. %s - %s | Tipo: %s | Distancia: %.2f km | Duración: %.2f min\n",
                    i + 1, rec.getCodigo(), rec.getNombre(), rec.getTipo(),
                    rec.calcularDistanciaTotal(), rec.calcularDuracionTotal()));
        }
        areaRecorridos.setText(sb.toString());
        mostrarEstado("Recorridos ordenados.", "estado-exito");
    }

    private void actualizarVista() {
        StringBuilder sb = new StringBuilder();
        Recorrido[] lista = recorridoDAO.listar();
        for (int i = 0; i < lista.length; i++) {
            Recorrido r = lista[i];
            sb.append("Código: ").append(r.getCodigo())
              .append(" | Nombre: ").append(r.getNombre())
              .append(" | Tipo: ").append(r.getTipo()).append("\n");
            sb.append(String.format("Distancia total: %.2f km | Tiempo base caminata: %d min | Tiempo ajustado: %.2f min",
                    r.calcularDistanciaTotal(), (int) r.calcularTiempoBase(), r.calcularTiempoAjustado())).append("\n");
            if (r instanceof RecorridoInterpretativo) {
                RecorridoInterpretativo ri = (RecorridoInterpretativo) r;
                sb.append(String.format("Minutos educativos: %d | ", ri.getTiempoActividadesEducativas()));
            }
            sb.append(String.format("Duración total: %.2f min | Factor dificultad: %.2f",
                    r.calcularDuracionTotal(), r.getFactorDificultad())).append("\n");
            sb.append("Guía: ").append(r.getGuiaAsignado() != null ? r.getGuiaAsignado().getNombre() + " (" + r.getGuiaAsignado().getCedula() + ")" : "Sin asignar");
            sb.append(" | Dispositivo: ").append(r.getDispositivoAsignado() != null ? r.getDispositivoAsignado().getDescripcion() + " (" + r.getDispositivoAsignado().getCodigo() + ")" : "Sin asignar").append("\n");
            sb.append("Senderos:\n");
            for (int j = 0; j < r.getCantidadSenderos(); j++) {
                Sendero s = r.getSendero(j);
                sb.append("  - ").append(s.getNombre()).append(" | ").append(s.getTiempoMinutos()).append(" min | ")
                  .append(String.format("%.2f", s.getLongitudKm())).append(" km | ")
                  .append(s.isHabilitado() ? "HABILITADO" : "CERRADO").append("\n");
            }
            sb.append("------------------------------\n");
        }
        areaRecorridos.setText(sb.toString());
    }
}