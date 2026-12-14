package org.empresaduoc.repository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.empresaduoc.model.Carga;
import org.empresaduoc.util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CargaRepository{
   private static CargaDAO cargaDAO = new SqlCargaDAO();
    private static ObservableList<Carga> cargas = FXCollections.observableArrayList();

    public static ObservableList<Carga> getCargas(){
        cargas.setAll(cargaDAO.listarTodas());
        return cargas;
    }
    public static boolean existeCodigo(String codigo){
        return cargaDAO.existeCodigo(codigo);
    }
    public static int contarCargasActivasPorCliente(String rut){
        int contador = 0;
        for(Carga c : getCargas()){
            if(c.getCliente() != null
                    && c.getCliente().getRut().equalsIgnoreCase(rut)
                    && !"Entregada".equalsIgnoreCase(c.getEstado())) {
                contador++;
            }
        }return contador;
    }
    public static boolean agregar(Carga carga){
        if(cargaDAO.insertar(carga)){
            cargas.add(carga);
            return true;
        }return false;
    }
    public static boolean actualizar(Carga carga){
        if(cargaDAO.actualizar(carga)){
            cargas.setAll(cargaDAO.listarTodas());
            return true;
        }return false;
    }
    public static boolean eliminar(Carga carga){
        if(cargaDAO.eliminar(carga.getId())){
            cargas.remove(carga);
            return true;
        }return false;
    }
}
