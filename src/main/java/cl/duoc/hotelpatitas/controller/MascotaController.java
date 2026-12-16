package cl.duoc.hotelpatitas.controller;

import cl.duoc.hotelpatitas.dao.PersistenciaException;
import cl.duoc.hotelpatitas.model.*;
import cl.duoc.hotelpatitas.repository.DuenoRepository;
import cl.duoc.hotelpatitas.repository.MascotaRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class MascotaController {
    @FXML
    private TableView<Mascota> tablaMascotas;
    @FXML private TableColumn<Mascota, String> colCodigo;
    @FXML private TableColumn<Mascota, String> colNombre;
    @FXML private TableColumn<Mascota, String> colTipo;
    @FXML private TableColumn<Mascota, String> colDueno;
    @FXML private TableColumn<Mascota, String> colEstado;
    @FXML private TableColumn<Mascota, String> colCosto;
    @FXML private TableColumn<Mascota, String> colBano;

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtEdad;
    @FXML private TextField txtPeso;
    @FXML private TextField txtDias;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private ComboBox<Dueno> cmbDueno;
    @FXML private ComboBox<String> cmbTamano;
    @FXML private ComboBox<String> cmbPaseo;
    @FXML private ComboBox<String> cmbPelaje;
    @FXML private ComboBox<String> cmbInterior;
    @FXML private ComboBox<String> cmbJaula;
    @FXML private ComboBox<String> cmbHeno;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombreDueno;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtBuscar;
    @FXML private Label lblEstado;

    private final MascotaRepository mascotaRepository = new MascotaRepository();
    private final DuenoRepository duenoRepository = new DuenoRepository();
    private final ObservableList<Mascota> listaMascotas = FXCollections.observableArrayList();


    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Perro","Gato","Conejo");
        cmbEstado.getItems().addAll("Reservado","Hospedado","Retirado");
        cmbTamano.getItems().addAll("Pequeño","Mediano","Grande");
        cmbPelaje.getItems().addAll("Corto","Largo");
        cmbJaula.getItems().addAll("Pequeña","Grande");
        cmbPaseo.getItems().addAll("Si","No");
        cmbInterior.getItems().addAll("Si","No");
        cmbHeno.getItems().addAll("Si","No");

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTipo.setCellValueFactory(cellData -> {
            Mascota mascota = cellData.getValue();
            String tipo = "";
            if (mascota instanceof Perro) {
                tipo = "Perro";
            } else if (mascota instanceof Gato) {
                tipo = "Gato";
            } else if(mascota instanceof Conejo) {
                tipo = "Conejo";
            }
            return new SimpleStringProperty(tipo);
        });
        colDueno.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDueno().getNombreCompleto()));
        colCosto.setCellValueFactory(cellData -> new SimpleStringProperty("$" + cellData.getValue().calcularCostoEstadia()));
        colBano.setCellValueFactory(cellData -> {Mascota mascota = cellData.getValue();
        String costoBano = "No aplica";
        if (mascota instanceof Banable) {
            costoBano = "$" + ((Banable) mascota).calcularCostoBano();
        }
        return new SimpleStringProperty(costoBano);
        });

        limpiar();
        cargarDuenos();
        cargarMascotas();
    }

    private void cargarMascotas() {
        try {
            listaMascotas.setAll(mascotaRepository.listarTodos());
            tablaMascotas.setItems(listaMascotas);
            lblEstado.setText("Mascotas registradas: " + listaMascotas.size());
        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar las mascotas. Revisa MySQL y la conexion.", e);
        }
    }

    private void cargarDuenos() {
        try {
            cmbDueno.getItems().setAll(duenoRepository.listarTodos());
        } catch (PersistenciaException e) {
            mostrarError("No fue posible cargar los dueños. Revisa MySQL y la conexion.", e);
        }
    }

    private Mascota crearMascota(String estado) {
        String tipo = cmbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Debe seleccionar el tipo de mascota");
        }
        String codigo = txtCodigo.getText();
        String nombre = txtNombre.getText();
        int edad = Integer.parseInt(txtEdad.getText());
        double peso = Double.parseDouble(txtPeso.getText());
        int dias = Integer.parseInt(txtDias.getText());
        Dueno dueno = cmbDueno.getValue();

        if (tipo.equals("Perro")) {
            return new Perro(codigo, nombre, edad, peso, dias, estado, dueno, cmbTamano.getValue(), cmbPaseo.getValue().equals("Si"));
        } else if (tipo.equals("Gato")) {
            return new Gato(codigo, nombre, edad, peso, dias, estado, dueno, cmbPelaje.getValue(), cmbInterior.getValue().equals("Si"));
        }
        return new Conejo(codigo, nombre, edad, peso, dias, estado, dueno, cmbJaula.getValue(), cmbHeno.getValue().equals("Si"));
    }

    @FXML
    private void guardarMascota() {
        try {
            Mascota mascota = crearMascota("Reservado");
            mascotaRepository.guardar(mascota);
            cargarMascotas();
            limpiar();
        } catch (NumberFormatException e) {
            mostrarError("Edad, peso y dias de estadia deben ser numeros.", e);
        } catch (IllegalArgumentException e) {
            mostrarError("Datos invalidos", e);
        } catch (PersistenciaException e){
            mostrarError("No fue posible guardar la mascota.", e);
        }
    }

    @FXML
    private void actualizarMascota() {
        try {
            Mascota mascota = crearMascota(cmbEstado.getValue());
            mascotaRepository.actualizar(mascota);
            cargarMascotas();
            limpiar();
        } catch (NumberFormatException e) {
            mostrarError("Edad, peso y dias de estadia deben ser numeros.", e);
        } catch (IllegalArgumentException e ) {
            mostrarError("Datos invalidos", e);
        } catch (PersistenciaException e) {
            mostrarError("No fue posible actualizar la mascota", e);
        }
    }

    @FXML
    private void eliminarMascota() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona una mascota");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminacion");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionada.getNombre() + "?");
        confirmacion.setContentText("Esta accion eliminara el registro de la base de datos.");
        confirmacion.showAndWait().filter(respuesta -> respuesta == ButtonType.OK).ifPresent(respuesta -> {
            try {
                mascotaRepository.eliminar(seleccionada.getCodigo());
            } catch (PersistenciaException e) {
                mostrarError("No fue posible eliminar la mascota.", e);
            }
        });
        cargarMascotas();
    }

    @FXML
    private void seleccionarMascota() {
        Mascota seleccionada = tablaMascotas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona una mascota");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de seleccionar.");
            alerta.showAndWait();
            return;
        }
        limpiar();
        txtCodigo.setText(seleccionada.getCodigo());
        txtNombre.setText(seleccionada.getNombre());
        txtEdad.setText(Integer.toString(seleccionada.getEdad()));
        txtPeso.setText(Double.toString(seleccionada.getPeso()));
        txtDias.setText(Integer.toString(seleccionada.getDiasEstadia()));
        cmbEstado.setValue(seleccionada.getEstado());
        cmbDueno.setValue(seleccionada.getDueno());
        if (seleccionada instanceof Perro) {
            Perro perro = (Perro) seleccionada;
            cmbTipo.setValue("Perro");
            cmbTamano.setValue(perro.getTamano());
            if (perro.isRequierePaseo()) {
                cmbPaseo.setValue("Si");
            }
        } else if (seleccionada instanceof Gato) {
            Gato gato = (Gato) seleccionada;
            cmbTipo.setValue("Gato");
            cmbPelaje.setValue(gato.getTipoPelaje());
            if (gato.isEsInterior()) {
                cmbInterior.setValue("Si");
            }
        } else if (seleccionada instanceof Conejo) {
            Conejo conejo = (Conejo) seleccionada;
            cmbTipo.setValue("Conejo");
            cmbJaula.setValue(conejo.getTamanoJaula());
            if (conejo.isRequiereHeno()) {
                cmbHeno.setValue("Si");
            }
        }
    }

    @FXML
    private void buscarMascota() {
        String texto = txtBuscar.getText();
        ObservableList<Mascota> resultado = FXCollections.observableArrayList();
        for (Mascota mascota : listaMascotas) {
            if (mascota.getCodigo().contains(texto) || mascota.getDueno().getRut().contains(texto)) {
                resultado.add(mascota);
            }
        }
        tablaMascotas.setItems(resultado);
        lblEstado.setText("Mascotas encontradas: " + resultado.size());
    }

    @FXML
    private void agregarDueno() {
        try {
            Dueno dueno = new Dueno(txtRut.getText(), txtNombreDueno.getText(), txtTelefono.getText());
            duenoRepository.guardar(dueno);
            cargarDuenos();
            cmbDueno.setValue(dueno);
            txtRut.clear();
            txtNombreDueno.clear();
            txtTelefono.clear();
        } catch (IllegalArgumentException e) {
            mostrarError("Datos del dueño invalidos", e);
        } catch (PersistenciaException e) {
            mostrarError("No fue posible registrar el dueño.", e);
        }
    }

    @FXML
    private void limpiar() {
        txtCodigo.clear();
        txtNombre.clear();
        txtEdad.clear();
        txtPeso.clear();
        txtDias.clear();
        cmbTipo.setValue(null);
        cmbEstado.setValue("Reservado");
        cmbDueno.setValue(null);
        cmbTamano.setValue(null);
        cmbPelaje.setValue(null);
        cmbJaula.setValue(null);
        cmbPaseo.setValue("No");
        cmbInterior.setValue("No");
        cmbHeno.setValue("No");
    }

    private void mostrarError(String mensaje, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(e.getMessage());
        alert.showAndWait();
        lblEstado.setText("Se produjo un error.");
    }

}