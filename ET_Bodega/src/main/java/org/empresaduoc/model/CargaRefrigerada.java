package org.empresaduoc.model;

public class CargaRefrigerada extends Carga{
    private int temperatura;
    private String producto;

    public CargaRefrigerada(int id, String codigo, String descripcion,
                            int pallets, int dias, String estado,
                            Cliente cliente, int temperatura, String producto){
        super(id, codigo, descripcion, pallets, dias, estado, cliente);
        this.temperatura = temperatura;
        this.producto = producto;
    }
    public int getTemperatura(){return temperatura;}
    public void setTemperatura(int temperatura) {this.temperatura = temperatura;}
    public String getProducto(){return producto;}
    public void setProducto(String producto){this.producto = producto;}
