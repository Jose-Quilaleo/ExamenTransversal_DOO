package org.empresaduoc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.empresaduoc.app.AppNavigator;
import org.empresaduoc.model.Carga;
import org.empresaduoc.model.CargaGeneral;
import org.empresaduoc.model.CargaPeligrosa;
import org.empresaduoc.model.CargaRefrigerada;
import org.empresaduoc.model.Cliente;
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
     private Carga cargaActual = null;
     private Carga cargaActual = null;

    @FXML
    public void initialize(){
        cmbEstado.getItems().addAll(Carga.ESTADOS);
        cmbEstado.setValue(Carga.ESTADOS[0]);
        cmbEstado.setDisable(true);
        cmbTipo.setOnAction(e -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();
    }
     private void actualizarCamposPorTipo(){
        String tipo = cmbTipo.getValue();
        boolean general = "Carga general".equals(tipo);
        boolean refrigerada = "Carga refrigerada".equals(tipo);
        boolean peligrosa = "Carga peligrosa".equals(tipo);

        txtPeso.setDisable(!general);
        cmbEmbalaje.setDisable(!general);
        txtTemperatura.setDisable(!refrigerada);
        cmbProducto.setDisable(!refrigerada);
        txtRiesgo.setDisable(!peligrosa);
        cmbVentilacion.setDisable(!peligrosa);
    }
     public void initData(Carga carga){
        this.cargaActual = carga;
        if(carga != null){
            cmbTipo.setValue(carga.getTipo());
            cmbTipo.setDisable(true);
            actualizarCamposPorTipo();

            txtCodigo.setText(carga.getCodigo());
            txtCodigo.setDisable(true);
            txtDescripcion.setText(carga.getDescripcion());
            txtPallets.setText(String.valueOf(carga.getPallets()));
            txtDias.setText(String.valueOf(carga.getDias()));
            cmbEstado.setValue(carga.getEstado());
            cmbEstado.setDisable(false);

            txtRut.setText(carga.getCliente().getRut());
            txtNombre.setText(carga.getCliente().getNombre());
            txtTelefono.setText(String.valueOf(carga.getCliente().getTelefono()));
            txtRut.setDisable(true);
            txtNombre.setDisable(true);
            txtTelefono.setDisable(true);

            if(carga instanceof CargaGeneral){
                CargaGeneral g = (CargaGeneral) carga;
                txtPeso.setText(String.valueOf(g.getPesoKg()));
                cmbEmbalaje.setValue(g.getEmbalaje());
            }else if (carga instanceof CargaRefrigerada){
                CargaRefrigerada r = (CargaRefrigerada) carga;
                txtTemperatura.setText(String.valueOf(r.getTemperatura()));
                cmbProducto.setValue(r.getProducto());
            }else if(carga instanceof CargaPeligrosa){
                CargaPeligrosa p = (CargaPeligrosa) carga;
                txtRiesgo.setText(String.valueOf(p.getClaseRiesgo()));
                cmbVentilacion.setValue(p.getVentilacion());
            }
        }
    }
     @FXML
    private void guardarCarga(){
        String tipo = cmbTipo.getValue() == null ? "" : cmbTipo.getValue().trim();
        String codigo = txtCodigo.getText().trim().toUpperCase();
        String descripcion = txtDescripcion.getText().trim();
        String palletsTexto = txtPallets.getText().trim();
        String diasTexto = txtDias.getText().trim();
        String estado = cmbEstado.getValue();
        String rut = txtRut.getText().trim().toUpperCase();
        String nombre = txtNombre.getText().trim();
        String telefonoTexto = txtTelefono.getText().trim();

        if(tipo.isEmpty()){
            lblMensaje.setText("El tipo es obligatorio");
            return;
        }
        if(cargaActual == null){
            String prefijo;
            if(tipo.equals("Carga general")){
                prefijo = "CG";
            }else if (tipo.equals("Carga refrigerada")){
                prefijo = "CR";
            }else{
                prefijo = "CP";
            }
            if(codigo.isEmpty()){
                lblMensaje.setText("El código es obligatorio");
                return;
            }
            if(!codigo.matches(prefijo + "-[0-9]{4}")){
                lblMensaje.setText("El código debe tener el formato " + prefijo + "-1234");
                return;
            }
            if(CargaRepository.existeCodigo(codigo)){
                lblMensaje.setText("El código " + codigo + " ya está registrado");
                return;
            }
        }else{
            codigo = cargaActual.getCodigo();
        }
        if(descripcion.isEmpty()){
            lblMensaje.setText("La descripción es obligatoria");
            return;
        }

        int pallets;
        try { pallets = Integer.parseInt(palletsTexto);
            if(pallets < 1 || pallets > 100){
                lblMensaje.setText("Los pallets deben estar entre 1 y 100");
                return;
            }
        }catch(NumberFormatException e){
            lblMensaje.setText("Los pallets deben ser numéricos");
            return;
        }

        int dias;
        try{dias = Integer.parseInt(diasTexto);
            if(dias < 1 || dias > 365){
                lblMensaje.setText("Los dias de almacenaje deben estar entre 1 y 365");
                return;
            }
        }catch(NumberFormatException e){
            lblMensaje.setText("Los dias de almacenaje deben ser numericos");
            return;
        }

        if(rut.isEmpty()){
            lblMensaje.setText("El RUT es obligatorio");
            return;
        }
        if(!rut.matches("[0-9]{7,8}-[0-9K]")){
            lblMensaje.setText("El RUT debe tener el formato 12345678-9 (sin puntos y con guion)");
            return;
        }
        if(cargaActual == null && CargaRepository.contarCargasActivasPorCliente(rut) >= 3){
            lblMensaje.setText("El cliente ya tiene el máximo de 3 cargas activas");
            return;
        }
        if(nombre.isEmpty()){
            lblMensaje.setText("El nombre del cliente es obligatorio");
            return;
        }
        if (!telefonoTexto.matches("[0-9]{9}")){
            lblMensaje.setText("El telefono debe tener 9 dígitos");
            return;
        }
        int telefono = Integer.parseInt(telefonoTexto);
        Cliente cliente = new Cliente(rut, nombre, telefono);

        boolean bien;
        if(tipo.equals("Carga general")){
            String pesoTexto = txtPeso.getText().trim();
            int peso;
            try{peso = Integer.parseInt(pesoTexto);
                if (peso < 1 || peso > 5000) { lblMensaje.setText("El peso por pallet tiene que estar entre 1 y 5000 kg");
                    return;
                }
            }catch(NumberFormatException e){
                lblMensaje.setText("El peso por pallet debe ser numérico");
                return;
            }
            String embalaje = cmbEmbalaje.getValue();
            if(embalaje == null){
                lblMensaje.setText("El embalqje es obligatorio");
                return;
            }
            if(cargaActual == null){
                CargaGeneral nueva = new CargaGeneral(0, codigo, descripcion, pallets, dias, estado, cliente, peso, embalaje);
                bien = CargaRepository.agregar(nueva);
            }else{
                cargaActual.setDescripcion(descripcion);
                cargaActual.setPallets(pallets);
                cargaActual.setDias(dias);
                cargaActual.setEstado(estado);
                CargaGeneral g = (CargaGeneral) cargaActual;
                g.setPesoKg(peso);
                g.setEmbalaje(embalaje);
                bien = CargaRepository.actualizar(cargaActual);
            }
        }else if(tipo.equals("Carga refrigerada")){
            String tempTexto = txtTemperatura.getText().trim();
            int temperatura;
            try{temperatura = Integer.parseInt(tempTexto);
                if(temperatura < -25 || temperatura > 10){
                    lblMensaje.setText("La temperatura debe estar entre -25 y 10 °C");
                    return;
                }
            }catch(NumberFormatException e){
                lblMensaje.setText("La temperatura debe ser numérica");
                return;
            }
            String producto = cmbProducto.getValue();
            if(producto == null){
                lblMensaje.setText("El tipo de producto es obligatorio");
                return;
            }
            if(cargaActual == null){
                CargaRefrigerada nueva = new CargaRefrigerada(0, codigo, descripcion, pallets, dias, estado, cliente, temperatura, producto);
                bien = CargaRepository.agregar(nueva);
            }else{
                cargaActual.setDescripcion(descripcion);
                cargaActual.setPallets(pallets);
                cargaActual.setDias(dias);
                cargaActual.setEstado(estado);
                CargaRefrigerada r = (CargaRefrigerada) cargaActual;
                r.setTemperatura(temperatura);
                r.setProducto(producto);
                bien = CargaRepository.actualizar(cargaActual);
            }
        }else{
            String riesgoTexto = txtRiesgo.getText().trim();
            int riesgo;
            try{riesgo = Integer.parseInt(riesgoTexto);
                if(riesgo < 1 || riesgo > 9){
                    lblMensaje.setText("La clase de riesgo debe estar entre 1 y 9");
                    return;
                }
            }catch(NumberFormatException e){
                lblMensaje.setText("La clase de riesgo debe ser numérica");
                return;
            }
            String ventilacion = cmbVentilacion.getValue();
            if(ventilacion == null){
                lblMensaje.setText("La ventilación es obligatoria");
                return;
            }
            if(cargaActual == null){
                CargaPeligrosa nueva = new CargaPeligrosa(0, codigo, descripcion, pallets, dias, estado, cliente, riesgo, ventilacion);
                bien = CargaRepository.agregar(nueva);
            }else{
                cargaActual.setDescripcion(descripcion);
                cargaActual.setPallets(pallets);
                cargaActual.setDias(dias);
                cargaActual.setEstado(estado);
                CargaPeligrosa p = (CargaPeligrosa) cargaActual;
                p.setClaseRiesgo(riesgo);
                p.setVentilacion(ventilacion);
                bien = CargaRepository.actualizar(cargaActual);
            }
        }

        if(bien){
            AppNavigator.showView("lista-view.fxml", "Bodega y logística");
        }else{
            lblMensaje.setText("Error al guardar en la base de datos");
        }
    }
    @FXML
    private void volverLista(){
        AppNavigator.showView("lista-view.fxml", "Bodega y logística");
    }
}


    
    
   
    
}
