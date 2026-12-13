package org.empresaduoc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.empresaduoc.app.AppNavigator;
import org.empresaduoc.model.Carga;
import org.empresaduoc.repository.CargaRepository;

public class FormController {
    @FXML private TextField txtc;
    @FXML private Label lblMensaje;

    private Carga cargaActual = null;
    public void initData(Carga carga){
        this.cargaActual = carga;
        if(carga != null){
        }
    }

    @FXML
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
