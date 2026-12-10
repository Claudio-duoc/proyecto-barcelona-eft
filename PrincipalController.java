package cl.duoc.barcelona.controller;

import cl.duoc.barcelona.dao.RefuerzoDAOImpl;
import cl.duoc.barcelona.model.Refuerzo;
import cl.duoc.barcelona.repository.RefuerzoRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PrincipalController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Refuerzo> tablaRefuerzos;
    @FXML private TableColumn<Refuerzo, String> colCodigo;
    @FXML private TableColumn<Refuerzo, String> colNombre;
    @FXML private TableColumn<Refuerzo, String> colTipo;
    @FXML private TableColumn<Refuerzo, String> colVentana;
    @FXML private TableColumn<Refuerzo, String> colEstado;
    @FXML private TableColumn<Refuerzo, Number> colCostoTotal;

    private final RefuerzoRepository repository = new RefuerzoRepository(new RefuerzoDAOImpl());
    private final ObservableList<Refuerzo> listaMaestra = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombre()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipoRefuerzo()));
        colVentana.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getVentanaMercado().toString()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
        colCostoTotal.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().calcularCostoTotal()));

        FilteredList<Refuerzo> filtrada = new FilteredList<>(listaMaestra, p -> true);
        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> {
            String filtro = nuevo.toLowerCase().trim();
            filtrada.setPredicate(r -> {
                if (filtro.isEmpty()) return true;
                return r.getCodigo().toLowerCase().contains(filtro) ||
                       r.getVentanaMercado().getCodigoVentana().toLowerCase().contains(filtro);
            });
        });

        tablaRefuerzos.setItems(filtrada);
        cargarDatos();
    }

    public void cargarDatos() {
        try {
            listaMaestra.setAll(repository.obtenerTodos());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    @FXML
    private void abrirNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void abrirEditar() {
        Refuerzo seleccionado = tablaRefuerzos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un refuerzo de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    private void abrirFormulario(Refuerzo refuerzoEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/barcelona/view/FormularioView.fxml"));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(getClass().getResource("/cl/duoc/barcelona/view/estilos.css").toExternalForm());

            FormularioController ctrl = loader.getController();
            ctrl.inicializarDatos(repository, refuerzoEditar);

            Stage stage = new Stage();
            stage.setTitle(refuerzoEditar == null ? "Nuevo Refuerzo" : "Editar Refuerzo");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();

            cargarDatos();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", e.getMessage());
        }
    }

    @FXML
    private void eliminarSeleccionado() {
        Refuerzo seleccionado = tablaRefuerzos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un refuerzo para eliminar.");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar el registro " + seleccionado.getCodigo() + "?", ButtonType.YES, ButtonType.NO);
        if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            try {
                repository.eliminar(seleccionado.getCodigo());
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
