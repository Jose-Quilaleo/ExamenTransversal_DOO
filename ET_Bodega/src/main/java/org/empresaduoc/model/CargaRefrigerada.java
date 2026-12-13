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
    @Override
    public int calcularCosto(){
        int coste = 8000;
        if (temperatura < 0){
            coste += 2000;
        }return coste * getPallets() * getDias();
    }
    @Override
    public String getTipo(){return "Carga refrigerada";}
    @Override
    public String requisitoManipulacion(){
        String prod = "";
        if (producto != null){
            prod = producto.toLowerCase();
        }
        return "Carga refrigerada: camara de frío a " + temperatura + " °C (" + prod + ")";
    }
}
