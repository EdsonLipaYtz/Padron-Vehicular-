package pe.edu.upeu.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import pe.edu.upeu.model.Verificacion;
import pe.edu.upeu.repository.VerificacionRepository;

public class VehiculoController {
    // Estas variables se conectan con el diseño FXML (fx:id)
    @FXML private TextField txtPlaca, txtPropietario, txtBuscar;
    @FXML private ComboBox<String> cmbResultado;
    @FXML private DatePicker dpFecha, dpVigencia;
    @FXML private TableView<Verificacion> tablaVehiculos;
    // Agrega estas dos líneas debajo de las otras variables @FXML
    @FXML private ComboBox<String> cmbFiltroResultado;
    @FXML private CheckBox chkSoloVigentes;

    private ObservableList<Verificacion> datosMaestros = FXCollections.observableArrayList();
    private FilteredList<Verificacion> datosFiltrados;
    private VerificacionRepository repo = new VerificacionRepository();

    @FXML
    public void initialize() {
        // Llenamos las opciones del ComboBox
        cmbResultado.setItems(FXCollections.observableArrayList("Aprobado", "Rechazado"));

        configurarColumnas();

        // Preparamos la lista para que soporte filtros
        datosFiltrados = new FilteredList<>(datosMaestros, p -> true);

        // Esta parte hace que la tabla se actualice mientras escribes en el buscador
        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            datosFiltrados.setPredicate(v -> {
                if (newValue == null || newValue.isEmpty()) return true;
                return v.getPlaca().toLowerCase().contains(newValue.toLowerCase());
            });
        });

        tablaVehiculos.setItems(datosFiltrados);
    }

    @FXML
    private void registrar() {
        // Creamos el objeto con lo que escribiste en las cajitas
        Verificacion v = new Verificacion(
                txtPlaca.getText(),
                txtPropietario.getText(),
                cmbResultado.getValue(),
                dpFecha.getValue(),
                dpVigencia.getValue()
        );

        repo.agregar(v);
        datosMaestros.add(v); // Se agrega a la tabla automáticamente
        limpiarCampos();
    }

    private void configurarColumnas() {
        // Creamos las columnas de la tabla de forma manual
        TableColumn<Verificacion, String> colPlaca = new TableColumn<>("Placa");
        colPlaca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPlaca()));

        TableColumn<Verificacion, String> colProp = new TableColumn<>("Propietario");
        colProp.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPropietario()));

        TableColumn<Verificacion, String> colRes = new TableColumn<>("Resultado");
        colRes.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getResultado()));

        tablaVehiculos.getColumns().addAll(colPlaca, colProp, colRes);
    }

    private void limpiarCampos() {
        txtPlaca.clear();
        txtPropietario.clear();
        cmbResultado.setValue(null);
        dpFecha.setValue(null);
        dpVigencia.setValue(null);
    }
}