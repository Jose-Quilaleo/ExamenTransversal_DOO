package org.empresaduoc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.empresaduoc.app.AppNavigator;
import org.empresaduoc.model.Carga;
import org.empresaduoc.repository.CargaRepository;

public class ListaController {
    @FXML private TableView<Carga> tablaCarga;
    @FXML private TableColumn<Carga,Integer> colId;

    @FXML
    public void initialize(){
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        tablaCarga.setItems(CargaRepository.getCargas());
    }
    @FXML
    private void abrirFormulario(){
        AppNavigator.showView("form-view.fxml"," ");
    }
    @FXML
    private void editarCarga(){
        Carga seleccionado = tablaCarga.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            AppNavigator.showViewWithData("form-view.fxml","Editar Consulta",seleccionado);
        }
    }
    @FXML
    private void eliminarCarga(){
        Carga seleccionado = tablaCarga.getSelectionModel().getSelectedItem();
        if(seleccionado != null){
            CargaRepository.eliminar(seleccionado);
            tablaCarga.getItems().remove(seleccionado);
        }
    }
}
