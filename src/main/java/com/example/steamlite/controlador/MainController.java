package com.example.steamlite.controlador;

import com.example.steamlite.modelo.ProductoDigital;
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
import com.example.steamlite.repository.ProductoRepository;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;


import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class MainController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<ProductoDigital> tablaProductos;
    @FXML private TableColumn<ProductoDigital, String> colCodigo;
    @FXML private TableColumn<ProductoDigital, String> colTipo;
    @FXML private TableColumn<ProductoDigital, String> colNombre;
    @FXML private TableColumn<ProductoDigital, String> colEstudio;
    @FXML private TableColumn<ProductoDigital, String> colEstado;
    @FXML private TableColumn<ProductoDigital, Number> colPrecioFinal;

    private final ProductoRepository repository = new ProductoRepository();
    private final ObservableList<ProductoDigital> listaObservable = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        configurarColumnas();
        cargarDatos();
        configurarFiltroEnTiempoReal();
    }

    private void configurarColumnas() {
        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigo()));
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipo()));
        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colEstudio.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDesarrollador().getNombreEstudio()));
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));
        // Polimorfismo en acción: llama a calcularPrecioFinal() de Juego o DLC
        colPrecioFinal.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().calcularPrecioFinal()));
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setGroupingSeparator('.');
        DecimalFormat formatoPrecio = new DecimalFormat("#,##0", simbolos);

        colPrecioFinal.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Number precio, boolean empty) {
                super.updateItem(precio, empty);
                if (empty || precio == null) {
                    setText(null);
                } else {
                    setText(formatoPrecio.format(precio.doubleValue()));
                }
            }
        });
    }


    public void cargarDatos() {
        try {
            listaObservable.setAll(repository.obtenerTodos());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar los productos: " + e.getMessage());
        }
    }

    private void configurarFiltroEnTiempoReal() {
        FilteredList<ProductoDigital> listaFiltrada = new FilteredList<>(listaObservable, p -> true);

        txtBuscar.textProperty().addListener((obs, viejoValor, nuevoValor) -> {
            listaFiltrada.setPredicate(producto -> {
                if (nuevoValor == null || nuevoValor.isBlank()) {
                    return true;
                }
                String filtro = nuevoValor.toLowerCase();
                return producto.getCodigo().toLowerCase().contains(filtro)
                        || producto.getNombre().toLowerCase().contains(filtro)
                        || producto.getTipo().toLowerCase().contains(filtro);
            });
        });

        tablaProductos.setItems(listaFiltrada);
    }

    @FXML
    private void abrirNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void abrirEditar() {
        ProductoDigital seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un producto de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    private void abrirFormulario(ProductoDigital productoEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/steamlite/formulario-view.fxml"));
            Scene scene = new Scene(loader.load());

            FormularioController controller = loader.getController();
            controller.inicializarDatos(repository, this, productoEditar);

            Stage stage = new Stage();
            stage.setTitle(productoEditar == null ? "Nuevo Producto" : "Editar Producto");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void eliminarProducto() {
        ProductoDigital seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un producto de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar " + seleccionado.getNombre() + "?");
        confirmacion.setContentText("Esta acción borrará el registro de la base de datos.");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                if (repository.borrar(seleccionado.getCodigo())) {
                    cargarDatos();
                }
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error SQL", "No se pudo eliminar: " + e.getMessage());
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