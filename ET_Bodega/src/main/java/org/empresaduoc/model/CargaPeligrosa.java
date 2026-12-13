package org.empresaduoc.model;

public class CargaPeligrosa extends Carga{
    private int claseRiesgo;
    private String ventilacion;

    public CargaPeligrosa(int id, String codigo, String descripcion,
                          int pallets, int dias, String estado,
                          Cliente cliente, int claseRiesgo, String ventilacion){
        super(id, codigo, descripcion, pallets, dias, estado, cliente);
        this.claseRiesgo = claseRiesgo;
        this.ventilacion = ventilacion;
    }
    public int getClaseRiesgo(){return claseRiesgo;}
    public void setClaseRiesgo(int claseRiesgo){this.claseRiesgo = claseRiesgo;}
    public String getVentilacion(){return ventilacion;}
    public void setVentilacion(String ventilacion){this.ventilacion = ventilacion;}
}
