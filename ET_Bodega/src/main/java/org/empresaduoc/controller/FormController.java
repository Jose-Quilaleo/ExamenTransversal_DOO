package org.empresaduoc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.empresaduoc.app.AppNavigator;
import org.empresaduoc.model.Carga;
import org.empresaduoc.repository.CargaRepository;

public class FormController {
     @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtPallets;
    @FXML private TextField txtDias;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtPeso;
    @FXML private ComboBox<String> cmbEmbalaje;
    @FXML private TextField txtTemperatura;
    @FXML private ComboBox<String> cmbProducto;
    @FXML private TextField txtRiesgo;
    @FXML private ComboBox<String> cmbVentilacion;
    @FXML private Label lblMensaje;
   
    private void guardarCarga(){
        if(cargaActual == null) {
            int nuevoId = 1 + CargaRepository.getCargas().size();
            CargaRepository.agregar(new Carga(nuevoId,));
        }else{
            cargaActual.set;
            CargaRepository.actualizar(cargaActual);
        }
        AppNavigator.showView("lista-view.fxml","");
    }
    @FXML
    private void  volverLista(){
        AppNavigator.showView("lista-view.fxml","");
    }
}
