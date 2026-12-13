package org.empresaduoc.model;

public abstract class Carga implements Manipulable{
    public static final String[] ESTADOS = {"Recibida", "Almacenada", "En despacho", "Entregada"};
    private int id;
    private String codigo;
    private String descripcion;
    private int pallets;
    private int dias;
    private String estado;
    private Cliente cliente;

    public Carga(int id, String codigo, String descripcion, int pallets,
                 int dias, String estado, Cliente cliente){
        this.id = id;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.pallets = pallets;
        this.dias = dias;
        this.estado = estado;
        this.cliente = cliente;
    }
    public int getId(){return id;}
    public void setId(int id){this.id = id;}
    public String getCodigo(){return codigo;}
    public String getDescripcion(){return descripcion;}
    public void setDescripcion(String descripcion) {this.descripcion = descripcion;}
    public int getPallets(){return pallets;}
    public void setPallets(int pallets) {this.pallets = pallets;}
    public int getDias(){return dias;}
    public void setDias(int dias){this.dias = dias;}
    public String getEstado(){return estado;}
    public void setEstado(String estado){this.estado = estado;}
    public Cliente getCliente(){return cliente;}
    public void setCliente(Cliente cliente){this.cliente = cliente;}

    public abstract int calcularCosto();
    public abstract String getTipo();
    public int calcularCosto(int porcentajeDescuento) {
        int costoBase = calcularCosto();
        return costoBase - (costoBase * porcentajeDescuento/100);
    }

    public int getCosto(){return calcularCosto();}
    public String getNombreCliente(){
        if (cliente != null) {
            return cliente.getNombre();
        }return "";
    }
