package org.empresaduoc.model;

public class CargaGeneral extends Carga{
    private int pesoKg;
    private String embalaje;

    public CargaGeneral(int id, String codigo, String descripcion, int pallets,
                        int dias, String estado, Cliente cliente, int pesoKg,
                        String embalaje){
        super(id, codigo, descripcion, pallets, dias, estado, cliente);
        this.pesoKg = pesoKg;
        this.embalaje = embalaje;
    }
    public int getPesoKg(){return pesoKg;}
    public void setPesoKg(int pesoKg){this.pesoKg = pesoKg;}
    public String getEmbalaje(){return embalaje;}
    public void setEmbalaje(String embalaje){this.embalaje = embalaje;}

    @Override
    public int calcularCosto(){
        int coste = 3000;
        if (pesoKg > 1000){
            coste += 500;
        }return coste * getPallets() * getDias();
    }
    @Override
    public String getTipo(){
        return "Carga general";
    }
    @Override
    public String requisitoManipulacion(){
        String emb ="";
        if (embalaje != null){
            emb = embalaje.toLowerCase();
        }
        return "Carga general: transpapeleta o grua orquilla (" + pesoKg + " kg, " + emb + ")";
    }
}
