package com.example.steamlite.controlador;

import com.example.steamlite.modelo.*;
import com.example.steamlite.repository.ProductoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.SQLException;

public class FormularioController {

    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private ComboBox<Desarrollador> cmbEstudio;
    @FXML private Label lblExtra1;
    @FXML private TextField txtExtra1;
    @FXML private Label lblExtra2;
    @FXML private TextField txtExtra2;

    private ProductoRepository repository;
    private MainController mainController;
    private ProductoDigital productoEditar;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("JUEGO", "DLC");
        cmbTipo.setValue("JUEGO");
        cmbEstado.getItems().addAll("En revisión", "Disponible", "En oferta", "Retirado");
        cmbEstado.setValue("Disponible");
    }

    public void inicializarDatos(ProductoRepository repository, MainController mainController, ProductoDigital productoEditar) {
        this.repository = repository;
        this.mainController = mainController;
        this.productoEditar = productoEditar;

        try {
            cmbEstudio.getItems().setAll(repository.obtenerDesarrolladores());
            if (!cmbEstudio.getItems().isEmpty()) {
                cmbEstudio.setValue(cmbEstudio.getItems().get(0));
            }
        } catch (SQLException e) {
            mostrarError("Error cargando estudios: " + e.getMessage());
        }

        if (productoEditar != null) {
            lblTitulo.setText("Editar Producto");
            txtCodigo.setText(productoEditar.getCodigo());
            txtCodigo.setDisable(true);
            cmbTipo.setValue(productoEditar.getTipo());
            cmbTipo.setDisable(true);
            txtNombre.setText(productoEditar.getNombre());
            txtPrecio.setText(String.valueOf(productoEditar.getPrecioBase()));
            cmbEstado.setValue(productoEditar.getEstado());

            for (Desarrollador d : cmbEstudio.getItems()) {
                if (d.getCodigoEstudio().equals(productoEditar.getDesarrollador().getCodigoEstudio())) {
                    cmbEstudio.setValue(d);
                    break;
                }
            }

            if (productoEditar instanceof Juego) {
                Juego j = (Juego) productoEditar;
                txtExtra1.setText(j.getGenero());
                txtExtra2.setText(String.valueOf(j.getPesoGB()));
            } else if (productoEditar instanceof DLC) {
                DLC d = (DLC) productoEditar;
                txtExtra1.setText(d.getJuegoBase());
                txtExtra2.setText(d.getTipoContenido());
            }
        }
        cambiarTipo();
    }

    @FXML
    private void cambiarTipo() {
        if ("JUEGO".equals(cmbTipo.getValue())) {
            lblExtra1.setText("Género:");
            txtExtra1.setPromptText("Ej: Acción / Aventura");
            lblExtra2.setText("Peso (GB):");
            txtExtra2.setPromptText("Ej: 25.5");
        } else {
            lblExtra1.setText("Juego Base:");
            txtExtra1.setPromptText("Ej: Cyberpunk 2077");
            lblExtra2.setText("Tipo de Contenido:");
            txtExtra2.setPromptText("Ej: Expansión / Skin");
        }
    }

    @FXML
    private void guardar() {
        String codigo = txtCodigo.getText().trim().toUpperCase();
        String nombre = txtNombre.getText().trim();
        String precioStr = txtPrecio.getText().trim();
        String estado = cmbEstado.getValue();
        Desarrollador dev = cmbEstudio.getValue();
        String extra1 = txtExtra1.getText().trim();
        String extra2 = txtExtra2.getText().trim();

        if (!codigo.matches("STM-\\d{4}")) {
            mostrarError("El código debe tener formato STM-0000 (ej: STM-1002).");
            return;
        }
        if (nombre.isEmpty() || extra1.isEmpty() || extra2.isEmpty() || dev == null) {
            mostrarError("Todos los campos son obligatorios.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(precioStr);
            if (precio <= 0) {
                mostrarError("El precio base debe ser mayor a 0.");
                return;
            }
        } catch (NumberFormatException e) {
            mostrarError("El precio base debe ser un número válido.");
            return;
        }

        ProductoDigital producto;
        if ("JUEGO".equals(cmbTipo.getValue())) {
            double peso;
            try {
                peso = Double.parseDouble(extra2);
                if (peso <= 0) {
                    mostrarError("El peso en GB debe ser mayor a 0.");
                    return;
                }
            } catch (NumberFormatException e) {
                mostrarError("El peso en GB debe ser un número válido.");
                return;
            }
            producto = new Juego(codigo, nombre, precio, estado, dev, extra1, peso);
        } else {
            producto = new DLC(codigo, nombre, precio, estado, dev, extra1, extra2);
        }

        try {
            boolean exito = (productoEditar == null)
                    ? repository.guardar(producto)
                    : repository.modificar(producto);

            if (exito) {
                mainController.cargarDatos();
                cerrarVentana();
            }
        } catch (SQLException e) {
            mostrarError("Error al guardar en BD (verifica si el código ya existe): " + e.getMessage());
        }
    }

    @FXML
    private void cancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validación");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}