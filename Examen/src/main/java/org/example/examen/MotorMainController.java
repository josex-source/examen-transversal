package org.example.examen;

import Controller.TallerController;
import Model.Auto;
import Model.Camion;
import Model.Motocicleta;
import Model.Propietario;
import Model.TallerException;
import Model.Vehiculo;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.util.List;

public class MotorMainController {

    @FXML private TextField txtBuscar;
    @FXML private TextField txtPatente;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtKilometraje;
    @FXML private ComboBox<String> cbEstado;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private Label lblCampo1;
    @FXML private TextField txtCampo1;
    @FXML private Label lblCampo2;
    @FXML private TextField txtCampo2;
    @FXML private Label lblMensaje;
    @FXML private Label lblResumen;

    @FXML private TableView<Vehiculo> tablaVehiculos;
    @FXML private TableColumn<Vehiculo, String> colPatente;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colMarca;
    @FXML private TableColumn<Vehiculo, String> colModelo;
    @FXML private TableColumn<Vehiculo, Number> colAnio;
    @FXML private TableColumn<Vehiculo, String> colEstado;
    @FXML private TableColumn<Vehiculo, String> colPropietario;
    @FXML private TableColumn<Vehiculo, Number> colCosto;

    private final TallerController tallerController = new TallerController();
    private final ObservableList<Vehiculo> datosTabla = FXCollections.observableArrayList();

    @FXML
    public void initialize() throws TallerException {
        cbTipo.setItems(FXCollections.observableArrayList("AUTO", "MOTOCICLETA", "CAMION"));
        cbTipo.setValue("AUTO");

        cbEstado.setItems(FXCollections.observableArrayList(
                "RECIBIDO", "EN_REPARACION", "LISTO", "ENTREGADO"
        ));
        cbEstado.setValue("RECIBIDO");

        configurarColumnas();
        configurarCamposPorTipo("AUTO");

        cbTipo.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                configurarCamposPorTipo(newVal);
            }
        });

        tablaVehiculos.setItems(datosTabla);
        tablaVehiculos.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, seleccionado) -> {
            if (seleccionado != null) {
                cargarEnFormulario(seleccionado);
            }
        });

        refrescarTabla(tallerController.obtenerVehiculos());
    }

    private void configurarColumnas() {
        colPatente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPatente()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(obtenerNombreTipo(c.getValue())));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));
        colAnio.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getAnioFabricacion()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colPropietario.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getPropietario().getNombreCompleto() + " (" + c.getValue().getPropietario().getRut() + ")"
        ));
        colCosto.setCellValueFactory(c -> new SimpleDoubleProperty(c.getValue().calcularCostoMantencion()));
    }

    private void configurarCamposPorTipo(String tipo) {
        if ("MOTOCICLETA".equals(tipo)) {
            lblCampo1.setText("Cilindrada (cc):");
            txtCampo1.setPromptText("50 a 2000");
            lblCampo2.setText("Tipo Uso:");
            txtCampo2.setPromptText("URBANA / DEPORTIVA / TODOTERRENO");
        } else if ("CAMION".equals(tipo)) {
            lblCampo1.setText("Carga (Ton):");
            txtCampo1.setPromptText("Mayor a 0 hasta 45");
            lblCampo2.setText("Cant. Ejes:");
            txtCampo2.setPromptText("2 a 9");
        } else {
            lblCampo1.setText("Puertas (2-5):");
            txtCampo1.setPromptText("2 a 5");
            lblCampo2.setText("Combustible:");
            txtCampo2.setPromptText("BENCINA / DIESEL / ELECTRICO");
        }
    }

    @FXML
    private void onRegistrar() {
        try {
            Vehiculo nuevo = construirVehiculoDesdeFormulario(null);
            tallerController.registrarVehiculo(nuevo);
            refrescarTabla(tallerController.obtenerVehiculos());
            onLimpiarFormulario();
            mostrarOk("Vehículo registrado correctamente.");
        } catch (TallerException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un vehículo de la tabla para actualizar.");
            return;
        }
        try {
            Vehiculo actualizado = construirVehiculoDesdeFormulario(seleccionado.getPatente());
            actualizado.setEstado(cbEstado.getValue());
            tallerController.actualizarVehiculo(actualizado);
            refrescarTabla(tallerController.obtenerVehiculos());
            mostrarOk("Vehículo actualizado correctamente.");
        } catch (TallerException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        String patente = (seleccionado != null) ? seleccionado.getPatente() : txtPatente.getText();
        try {
            tallerController.eliminarVehiculo(patente);
            refrescarTabla(tallerController.obtenerVehiculos());
            onLimpiarFormulario();
            mostrarOk("Vehículo eliminado correctamente.");
        } catch (TallerException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onBuscar() {
        try {
            refrescarTabla(tallerController.buscarVehiculos(txtBuscar.getText()));
        } catch (TallerException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onLimpiarFiltro() {
        txtBuscar.clear();
        try {
            refrescarTabla(tallerController.obtenerVehiculos());
        } catch (TallerException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onLimpiarFormulario() {
        txtPatente.clear();
        txtPatente.setEditable(true);
        cbTipo.setDisable(false);
        cbTipo.setValue("AUTO");
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtKilometraje.clear();
        cbEstado.setValue("RECIBIDO");
        txtRut.clear();
        txtNombre.clear();
        txtTelefono.clear();
        txtCampo1.clear();
        txtCampo2.clear();
        tablaVehiculos.getSelectionModel().clearSelection();
    }

    private Vehiculo construirVehiculoDesdeFormulario(String patenteForzada) throws TallerException {
        String patente = (patenteForzada != null) ? patenteForzada : txtPatente.getText();
        String tipo = cbTipo.getValue();
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        String rut = txtRut.getText();
        String nombre = txtNombre.getText();
        String telefono = txtTelefono.getText();

        int anio = parsearEntero(txtAnio.getText(), "El año de fabricación debe ser un número entero.");
        double km = parsearDecimal(txtKilometraje.getText(), "El kilometraje debe ser un número válido.");

        if ("MOTOCICLETA".equals(tipo)) {
            int cilindrada = parsearEntero(txtCampo1.getText(), "La cilindrada debe ser un número entero.");
            return tallerController.crearMotocicleta(
                    patente, marca, modelo, anio, km, rut, nombre, telefono, cilindrada, txtCampo2.getText()
            );
        }
        if ("CAMION".equals(tipo)) {
            double carga = parsearDecimal(txtCampo1.getText(), "La capacidad de carga debe ser un número válido.");
            int ejes = parsearEntero(txtCampo2.getText(), "La cantidad de ejes debe ser un número entero.");
            return tallerController.crearCamion(
                    patente, marca, modelo, anio, km, rut, nombre, telefono, carga, ejes
            );
        }

        int puertas = parsearEntero(txtCampo1.getText(), "La cantidad de puertas debe ser un número entero.");
        return tallerController.crearAuto(
                patente, marca, modelo, anio, km, rut, nombre, telefono, puertas, txtCampo2.getText()
        );
    }

    private void cargarEnFormulario(Vehiculo v) {
        txtPatente.setText(v.getPatente());
        txtPatente.setEditable(false); // La patente no se modifica al editar
        cbTipo.setDisable(true);
        txtMarca.setText(v.getMarca());
        txtModelo.setText(v.getModelo());
        txtAnio.setText(String.valueOf(v.getAnioFabricacion()));
        txtKilometraje.setText(String.valueOf(v.getKilometraje()));
        cbEstado.setValue(v.getEstado());

        Propietario prop = v.getPropietario();
        if (prop != null) {
            txtRut.setText(prop.getRut());
            txtNombre.setText(prop.getNombreCompleto());
            txtTelefono.setText(prop.getTelefono());
        }

        if (v instanceof Auto auto) {
            cbTipo.setValue("AUTO");
            configurarCamposPorTipo("AUTO");
            txtCampo1.setText(String.valueOf(auto.getCantidadPuertas()));
            txtCampo2.setText(auto.getCombustible());
        } else if (v instanceof Motocicleta moto) {
            cbTipo.setValue("MOTOCICLETA");
            configurarCamposPorTipo("MOTOCICLETA");
            txtCampo1.setText(String.valueOf(moto.getCilindrada()));
            txtCampo2.setText(moto.getTipoUso());
        } else if (v instanceof Camion camion) {
            cbTipo.setValue("CAMION");
            configurarCamposPorTipo("CAMION");
            txtCampo1.setText(String.valueOf(camion.getCapacidadCargaToneladas()));
            txtCampo2.setText(String.valueOf(camion.getCantidadEjes()));
        }
    }

    private void refrescarTabla(List<Vehiculo> lista) {
        datosTabla.setAll(lista);
        long activos = lista.stream()
                .filter(v -> !"ENTREGADO".equalsIgnoreCase(v.getEstado()))
                .count();
        lblResumen.setText("Total en tabla: " + lista.size() + " | Activos sin entregar: " + activos + "/19");
    }

    private String obtenerNombreTipo(Vehiculo v) {
        if (v instanceof Auto) return "AUTO";
        if (v instanceof Motocicleta) return "MOTOCICLETA";
        if (v instanceof Camion) return "CAMION";
        return "VEHICULO";
    }

    private int parsearEntero(String valor, String mensajeError) throws TallerException {
        try {
            return Integer.parseInt(valor.trim());
        } catch (Exception e) {
            throw new TallerException(mensajeError);
        }
    }

    private double parsearDecimal(String valor, String mensajeError) throws TallerException {
        try {
            return Double.parseDouble(valor.trim().replace(",", "."));
        } catch (Exception e) {
            throw new TallerException(mensajeError);
        }
    }

    private void mostrarOk(String mensaje) {
        lblMensaje.setStyle("-fx-text-fill: #15803d; -fx-font-size: 12px; -fx-font-weight: bold;");
        lblMensaje.setText(mensaje);
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setStyle("-fx-text-fill: #b91c1c; -fx-font-size: 12px; -fx-font-weight: bold;");
        lblMensaje.setText(mensaje);
    }
}