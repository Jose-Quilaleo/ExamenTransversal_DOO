package org.empresaduoc.controller;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.empresaduoc.app.AppNavigator;
import org.empresaduoc.model.Carga;
import org.empresaduoc.repository.CargaRepository;
import java.util.Optional;
public class ListaController {
     @FXML private TableView<Carga> tablaCargas;
    @FXML private TableColumn<Carga, String> colCodigo;
    @FXML private TableColumn<Carga, String> colTipo;
    @FXML private TableColumn<Carga, String> colCliente;
    @FXML private TableColumn<Carga, String> colEstado;
    @FXML private TableColumn<Carga, Integer> colCosto;
    @FXML private TextField txtBuscar;
    @FXML private Label lblMensaje;
    private final ObservableList<Carga> cargas = FXCollections.observableArrayList();
    private FilteredList<Carga> cargasFiltradas;

    @FXML
    public void initialize(){
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));

        cargasFiltradas = new FilteredList<>(cargas, c -> true);
        txtBuscar.textProperty().addListener((obs, anterior, nuevo) -> {
            String filtro = nuevo == null ? "" : nuevo.trim().toLowerCase();
            cargasFiltradas.setPredicate(c -> filtro.isEmpty()
                    || c.getCodigo().toLowerCase().contains(filtro)
                    || c.getCliente().getRut().toLowerCase().contains(filtro)
                    || c.getCliente().getNombre().toLowerCase().contains(filtro));
        });
        SortedList<Carga> ordenadas = new SortedList<>(cargasFiltradas);
        ordenadas.comparatorProperty().bind(tablaCargas.comparatorProperty());
        tablaCargas.setItems(ordenadas);
        cargarDatos();
    }
    private void cargarDatos(){
        cargas.setAll(CargaRepository.getCargas());
    }

    @FXML
    private void abrirFormulario(){
        AppNavigator.showView("form-view.fxml", "Nueva Carga");
    }
    @FXML
    private void editarCarga(){
        Carga seleccionada = tablaCargas.getSelectionModel().getSelectedItem();
        if(seleccionada != null){
            AppNavigator.showViewWithData("form-view.fxml", "Editar Carga", seleccionada);
        }else{
            lblMensaje.setText("Seleccione una carga de la tabla");
        }
    }
    @FXML
    private void eliminarCarga(){
        Carga seleccionada = tablaCargas.getSelectionModel().getSelectedItem();
        if(seleccionada != null){
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION,
                    "¿Desea eliminar la carga " + seleccionada.getCodigo() + "?",
                    ButtonType.OK, ButtonType.CANCEL);
            alerta.setTitle("Confirmar eliminación");
            alerta.setHeaderText(null);

            Optional<ButtonType> respuesta = alerta.showAndWait();
            if(respuesta.isPresent() && respuesta.get() == ButtonType.OK){
                if(CargaRepository.eliminar(seleccionada)){
                    cargarDatos();
                    lblMensaje.setText("Carga eliminada");
                }else{
                    lblMensaje.setText("No se pudo eliminar la carga");
                }
            }
        }else{
            lblMensaje.setText("Seleccione una carga de la tabla");
        }
    }
  
}
