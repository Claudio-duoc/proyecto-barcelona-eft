package cl.duoc.barcelona.controller;

import cl.duoc.barcelona.model.*;
import cl.duoc.barcelona.repository.RefuerzoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormularioController {

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtCostoBase;
    @FXML private ComboBox<String> cmbPrioridad;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private ComboBox<VentanaMercado> cmbVentana;
    @FXML private ComboBox<String> cmbPosicion;
    @FXML private TextField txtEdad;
    @FXML private ComboBox<String> cmbArea;
    @FXML private TextField txtUnidades;
    @FXML private ComboBox<String> cmbEspecialidad;
    @FXML private TextField txtExperiencia;

    private RefuerzoRepository repository;
    private Refuerzo refuerzoEditar;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Fichaje", "Equipamiento Biomédico", "Especialista Técnico");
        cmbPrioridad.getItems().addAll("Alta", "Media", "Baja");
        cmbEstado.getItems().addAll("En Scouting", "En Negociación", "Aprobado", "Inscrito");
        cmbPosicion.getItems().addAll("Delantero", "Mediocampista", "Defensa", "Portero");
        cmbArea.getItems().addAll("Recuperación", "Análisis Táctico", "Prevención");
        cmbEspecialidad.getItems().addAll("Preparación Física", "Balón Parado", "Psicología");

        cmbTipo.setValue("Fichaje");
        cmbPrioridad.setValue("Alta");
        cmbEstado.setValue("En Scouting");
        cmbPosicion.setValue("Delantero");
        cmbArea.setValue("Recuperación");
        cmbEspecialidad.setValue("Preparación Física");
        onCambioTipo();
    }

    public void inicializarDatos(RefuerzoRepository repository, Refuerzo refuerzoEditar) throws Exception {
        this.repository = repository;
        this.refuerzoEditar = refuerzoEditar;
        cmbVentana.getItems().setAll(repository.obtenerVentanas());
        if (!cmbVentana.getItems().isEmpty()) {
            cmbVentana.setValue(cmbVentana.getItems().get(0));
        }

        if (refuerzoEditar != null) {
            cmbTipo.setValue(refuerzoEditar.getTipoRefuerzo());
            cmbTipo.setDisable(true);
            txtCodigo.setText(refuerzoEditar.getCodigo());
            txtCodigo.setDisable(true);
            txtNombre.setText(refuerzoEditar.getNombre());
            txtCostoBase.setText(String.valueOf(refuerzoEditar.getCostoBase()));
            cmbPrioridad.setValue(refuerzoEditar.getPrioridad());
            cmbEstado.setValue(refuerzoEditar.getEstado());
            for (VentanaMercado v : cmbVentana.getItems()) {
                if (v.getCodigoVentana().equals(refuerzoEditar.getVentanaMercado().getCodigoVentana())) {
                    cmbVentana.setValue(v);
                    break;
                }
            }
            onCambioTipo();

            if (refuerzoEditar instanceof Fichaje f) {
                cmbPosicion.setValue(f.getPosicion());
                txtEdad.setText(String.valueOf(f.getEdad()));
            } else if (refuerzoEditar instanceof EquipamientoBiomedico e) {
                cmbArea.setValue(e.getArea());
                txtUnidades.setText(String.valueOf(e.getCantidadUnidades()));
            } else if (refuerzoEditar instanceof EspecialistaTecnico esp) {
                cmbEspecialidad.setValue(esp.getEspecialidad());
                txtExperiencia.setText(String.valueOf(esp.getAniosExperiencia()));
            }
        }
    }

    @FXML
    private void onCambioTipo() {
        String tipo = cmbTipo.getValue();
        boolean esFichaje = "Fichaje".equals(tipo);
        boolean esEquip = "Equipamiento Biomédico".equals(tipo);
        boolean esEsp = "Especialista Técnico".equals(tipo);

        cmbPosicion.setDisable(!esFichaje);
        txtEdad.setDisable(!esFichaje);
        cmbArea.setDisable(!esEquip);
        txtUnidades.setDisable(!esEquip);
        cmbEspecialidad.setDisable(!esEsp);
        txtExperiencia.setDisable(!esEsp);
    }

    @FXML
    private void guardar() {
        try {
            String tipo = cmbTipo.getValue();
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            double costo = Double.parseDouble(txtCostoBase.getText());
            String prioridad = cmbPrioridad.getValue();
            String estado = cmbEstado.getValue();
            VentanaMercado ventana = cmbVentana.getValue();

            Refuerzo obj;
            if ("Fichaje".equals(tipo)) {
                obj = new Fichaje(codigo, nombre, costo, prioridad, estado, ventana, cmbPosicion.getValue(), Integer.parseInt(txtEdad.getText()));
            } else if ("Equipamiento Biomédico".equals(tipo)) {
                obj = new EquipamientoBiomedico(codigo, nombre, costo, prioridad, estado, ventana, cmbArea.getValue(), Integer.parseInt(txtUnidades.getText()));
            } else {
                obj = new EspecialistaTecnico(codigo, nombre, costo, prioridad, estado, ventana, cmbEspecialidad.getValue(), Integer.parseInt(txtExperiencia.getText()));
            }

            if (refuerzoEditar == null) {
                repository.registrar(obj);
            } else {
                repository.modificar(obj);
            }
            cerrarVentana();
        } catch (NumberFormatException e) {
            mostrarError("Ingrese valores numéricos válidos en costo, edad, unidades o experiencia.");
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void cerrarVentana() {
        ((Stage) txtCodigo.getScene().getWindow()).close();
    }

    private void mostrarError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de Validación");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
