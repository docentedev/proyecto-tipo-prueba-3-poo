package com.duoc.gamestore.controller;

import com.duoc.gamestore.model.Juego;
import com.duoc.gamestore.model.JuegoPlay5;
import com.duoc.gamestore.model.JuegoSwitch2;
import com.duoc.gamestore.repository.JuegosRepository;
import com.duoc.gamestore.repository.JuegosRepositoryImpl;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;
import java.util.Optional;

public class JuegosController {
    private Juego juegoSeleccionado = null;
    private final JuegosRepository repo;

    public JuegosController() {
        this.repo = new JuegosRepositoryImpl();
    }

    // Controles del Formulario
    @FXML private TextField txtTitulo;
    @FXML private TextField txtNota;
    @FXML private ComboBox<String> cmbPlataforma;
    @FXML private CheckBox chkFormatoEspecial;
    @FXML private Label lblModo;
    @FXML private Button btnGuardar;
    @FXML public Button btnEliminar;

    // Controles de la Tabla
    @FXML private TableView<Juego> tableJuegos;
    @FXML private TableColumn<Juego, Integer> colId;
    @FXML private TableColumn<Juego, String> colTitulo;
    @FXML private TableColumn<Juego, Double> colNota;
    @FXML private TableColumn<Juego, String> colPlataforma;
    @FXML private TableColumn<Juego, String> colRecomendacion;

    @FXML
    public void initialize() {
        configurarFormulario();
        configurarColumnas(); // <-- Nombre corregido (antes decía configurarTabla)
        cargarTabla();

        // Escucha selección de fila en la tabla
        tableJuegos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                cargarJuegoEnFormulario(seleccionado);
            }
        });
    }

    // <-- Método agregado (faltaba en tu clase)
    private void configurarFormulario() {
        cmbPlataforma.setItems(FXCollections.observableArrayList("Switch 2", "PlayStation 5"));

        cmbPlataforma.valueProperty().addListener((obs, anterior, actual) -> {
            if ("Switch 2".equals(actual)) {
                chkFormatoEspecial.setText("¿Es GameCard?");
                chkFormatoEspecial.setDisable(false);
            } else if ("PlayStation 5".equals(actual)) {
                chkFormatoEspecial.setText("¿Físico sin disco?");
                chkFormatoEspecial.setDisable(false);
            } else {
                chkFormatoEspecial.setText("Formato especial");
                chkFormatoEspecial.setDisable(true);
            }
        });
        cmbPlataforma.getSelectionModel().selectFirst();
    }

    private void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colNota.setCellValueFactory(new PropertyValueFactory<>("nota"));

        colPlataforma.setCellValueFactory(cellData -> {
            Juego j = cellData.getValue();
            if (j instanceof JuegoSwitch2) {
                JuegoSwitch2 sw2 = (JuegoSwitch2) j;
                return new SimpleStringProperty("Switch 2 (" + (sw2.isEsGameCard() ? "GameCard" : "Digital") + ")");
            } else if (j instanceof JuegoPlay5) {
                JuegoPlay5 ps5 = (JuegoPlay5) j;
                return new SimpleStringProperty("PS5 (" + (ps5.isFisicoSinFisico() ? "Físico sin disco" : "Con disco") + ")");
            }
            return new SimpleStringProperty("Otro");
        });

        colRecomendacion.setCellValueFactory(cellData -> {
            double nota = cellData.getValue().getNota();
            String estado = (nota >= 7.0) ? "Bueno para comprar" : "Malo para comprar";
            return new SimpleStringProperty(estado);
        });
    }

    private void cargarJuegoEnFormulario(Juego juego) {
        this.juegoSeleccionado = juego;
        txtTitulo.setText(juego.getTitulo());
        txtNota.setText(String.valueOf(juego.getNota()));

        if (juego instanceof JuegoSwitch2) {
            JuegoSwitch2 sw2 = (JuegoSwitch2) juego;
            cmbPlataforma.setValue("Switch 2");
            chkFormatoEspecial.setSelected(sw2.isEsGameCard());
        } else if (juego instanceof JuegoPlay5) {
            JuegoPlay5 ps5 = (JuegoPlay5) juego;
            cmbPlataforma.setValue("PlayStation 5");
            chkFormatoEspecial.setSelected(ps5.isFisicoSinFisico());
        }

        cmbPlataforma.setDisable(true);
        lblModo.setText("Modo: Editando ID #" + juego.getId());
        btnGuardar.setText("Actualizar Juego");
        btnEliminar.setDisable(false);

    }

    // metodo util para crear y actualizar
    @FXML
    public void guardarJuego() {

        String resultadoReglasDeNegocio = this.reglasDeNegocio();
        // Si no es un texto vacio, entonces entro a una regla de negocio que no se cumplio y el flujo se corta
        if (!resultadoReglasDeNegocio.equals("")) {
            mostrarAlerta("Error", resultadoReglasDeNegocio);
            return;
        }
        try {
            String titulo = txtTitulo.getText().trim();
            double nota = Double.parseDouble(txtNota.getText().trim());
            String plataforma = cmbPlataforma.getValue();
            boolean flagEspecial = chkFormatoEspecial.isSelected();

            if (titulo.isEmpty() || plataforma == null) {
                mostrarAlerta("Error", "Completa todos los campos.");
                return;
            }

            long id = (juegoSeleccionado != null) ? juegoSeleccionado.getId() : 0;

            Juego juegoGuardar;
            if ("Switch 2".equals(plataforma)) {
                juegoGuardar = new JuegoSwitch2(id, titulo, nota, flagEspecial);
            } else {
                juegoGuardar = new JuegoPlay5(id, titulo, nota, flagEspecial);
            }

            if (juegoSeleccionado == null) {
                repo.crearJuego(juegoGuardar);
            } else {
                repo.actualizarJuego(id, juegoGuardar);
            }

            limpiarFormulario();
            cargarTabla();

        } catch (NumberFormatException e) {
            mostrarAlerta("Dato inválido", "La nota debe ser un número decimal (ej: 8.5).");
        }
    }

    @FXML
    public void limpiarFormulario() {
        juegoSeleccionado = null;
        txtTitulo.clear();
        txtNota.clear();
        cmbPlataforma.setDisable(false);
        cmbPlataforma.getSelectionModel().selectFirst();
        chkFormatoEspecial.setSelected(false);
        tableJuegos.getSelectionModel().clearSelection();

        lblModo.setText("Modo: Nuevo Juego");
        btnGuardar.setText("Guardar Juego");
        btnEliminar.setDisable(true);
    }

    private void cargarTabla() {
        List<Juego> lista = repo.obtenerJuegos();
        tableJuegos.setItems(FXCollections.observableArrayList(lista));
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    public void eliminarJuego(ActionEvent actionEvent) {
        // 2. Configurar el cuadro de diálogo de confirmación
        Alert eliminarAlerta = new Alert(Alert.AlertType.CONFIRMATION);
        eliminarAlerta.setTitle("Confirmar eliminación");
        eliminarAlerta.setHeaderText("¿Estás seguro de eliminar '" + juegoSeleccionado.getTitulo() + "'?");
        eliminarAlerta.setContentText("Esta acción no se puede deshacer.");

        // 3. Mostrar alerta y esperar respuesta (la ejecución se pausa aquí)
        Optional<ButtonType> resultado = eliminarAlerta.showAndWait();

        // 4. Evaluar si el usuario presionó "Aceptar" (OK)
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            repo.eliminarJuegoPorId(juegoSeleccionado.getId()); // Llama a tu método DELETE en SQL
            limpiarFormulario();
            cargarTabla();
        }
    }

    private String reglasDeNegocio() {
        String mensaje = "";
        // Si titulo no esta vacio
        String titulo = txtTitulo.getText().trim();
        if (titulo.isEmpty()) {
            mensaje += "Titulo no puede estar vacio, ";
        }
        // Si nota se encuentra en rango
        double nota = -1;
        try {
            nota = Double.parseDouble(txtNota.getText().trim());
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
        }
        if (nota < 0 || nota > 10) {
            mensaje += "Nota solo puede estar entre 0 a 10";
        }
        return mensaje;
    }
}
