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
    public static final ObservableList<Carga> CARGAS =
            FXCollections.observableArrayList(
                    new Carga()
            );
    public static ObservableList<Carga> getCargas(){
        ObservableList<Carga> cargas = FXCollections.observableArrayList();
        String sql = "";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                cargas.add(new Carga(
                ));
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return cargas;
    }
    public static void agregar(Carga carga){
        String sql = "";
        try(Connection conn = Conexion.getConexion()){
            try (PreparedStatement stmtConsultas = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
                stmtConsultas.executeUpdate();
                try(ResultSet keys = stmtConsultas.getGeneratedKeys()){
                    if(keys.next()){
                        carga.setId(keys.getInt(1));
                    }
                }
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void actualizar(Carga cargaEditado){
        String sql = "";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public static void eliminar(Carga carga){
        String sql = "";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt  = conn.prepareStatement(sql)){
            stmt.setInt(1, carga.getId());
            stmt.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }