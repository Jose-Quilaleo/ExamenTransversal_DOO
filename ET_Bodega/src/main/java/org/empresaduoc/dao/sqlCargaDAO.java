package org.empresaduoc.dao;
import org.empresaduoc.model.*;
import org.empresaduoc.util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class sqlCargaDAO {
  @Override
    public List<Carga> listarTodas(){
        List<Carga> cargas = new ArrayList<>();
        String sql = "select car.id, car.codigo, car.tipo, car.descripcion, car.pallets, " +
                "car.peso_kg, car.embalaje, car.temperatura, car.producto, " +
                "car.clase_riesgo, car.ventilacion, alm.dias, alm.estado, " +
                "cli.rut, cli.nombre, cli.telefono " +
                "from cargas car " +
                "inner join almacenajes alm on car.id = alm.carga_id " +
                "inner join clientes cli on alm.cliente_rut = cli.rut";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                Cliente cliente = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getInt("telefono")
                );
                int id = rs.getInt("id");
                String codigo = rs.getString("codigo");
                String tipo = rs.getString("tipo");
                String descripcion = rs.getString("descripcion");
                int pallets = rs.getInt("pallets");
                int dias = rs.getInt("dias");
                String estado = rs.getString("estado");
                if("Carga general".equals(tipo)){
                    cargas.add(new CargaGeneral(id,codigo,descripcion,pallets,dias,estado,cliente,
                            rs.getInt("peso_kg"),rs.getString("embalaje")));
                }else if("Carga refrigerada".equals(tipo)){
                    cargas.add(new CargaRefrigerada(id,codigo,descripcion,pallets,dias,estado,cliente,
                            rs.getInt("temperatura"),rs.getString("producto")));
                }else{
                    cargas.add(new CargaPeligrosa(id,codigo,descripcion,pallets,dias,estado,cliente,
                            rs.getInt("clase_riesgo"),rs.getString("ventilacion")));
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }return cargas;
    }

    @Override
    public boolean existeCodigo(String codigo){
        String sql = "select 1 from cargas where codigo = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1,codigo);
            try(ResultSet rs = stmt.executeQuery()){
                return rs.next();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }return false;
    }

    @Override
    public boolean insertar(Carga carga){
        String sqlCli = "insert ignore into clientes (rut, nombre, telefono) values(?,?,?)";
        String sqlCarga = "insert into cargas (codigo, tipo, descripcion, pallets, peso_kg, embalaje, " +
                "temperatura, producto, clase_riesgo, ventilacion) values(?,?,?,?,?,?,?,?,?,?)";
        String sqlAlm = "insert into almacenajes (carga_id, cliente_rut, dias, estado) values(?,?,?,?)";
        try(Connection conn = Conexion.getConexion()){
            conn.setAutoCommit(false);
            try{
                try(PreparedStatement stmtCli = conn.prepareStatement(sqlCli)){
                    stmtCli.setString(1,carga.getCliente().getRut());
                    stmtCli.setString(2,carga.getCliente().getNombre());
                    stmtCli.setInt(3,carga.getCliente().getTelefono());
                    stmtCli.executeUpdate();
                }
                int cargaId = 0;
                try(PreparedStatement stmtCarga = conn.prepareStatement(sqlCarga, Statement.RETURN_GENERATED_KEYS)){
                    stmtCarga.setString(1,carga.getCodigo());
                    stmtCarga.setString(2,carga.getTipo());
                    stmtCarga.setString(3,carga.getDescripcion());
                    stmtCarga.setInt(4,carga.getPallets());
                    asignarDatosPropios(stmtCarga,carga,5);
                    stmtCarga.executeUpdate();
                    try(ResultSet keys = stmtCarga.getGeneratedKeys()){
                        if(keys.next()){
                            cargaId = keys.getInt(1);
                        }
                    }
                }
                int filasAlm;
                try(PreparedStatement stmtAlm = conn.prepareStatement(sqlAlm)){
                    stmtAlm.setInt(1,cargaId);
                    stmtAlm.setString(2,carga.getCliente().getRut());
                    stmtAlm.setInt(3,carga.getDias());
                    stmtAlm.setString(4,carga.getEstado());
                    filasAlm = stmtAlm.executeUpdate();
                }
                carga.setId(cargaId);
                conn.commit();
                return cargaId > 0 && filasAlm > 0;
            }catch(SQLException e){
                conn.rollback();
                e.printStackTrace();
            }
        }catch (SQLException e){
            e.printStackTrace();
        }return false;
    }

    @Override
    public boolean actualizar(Carga carga){
        String sqlCarga = "update cargas set descripcion = ?, pallets = ?, peso_kg = ?, embalaje = ?, " +
                "temperatura = ?, producto = ?, clase_riesgo = ?, ventilacion = ? where id = ?";
        String sqlAlm = "update almacenajes set dias = ?, estado = ? where carga_id = ?";
        try(Connection conn = Conexion.getConexion()){
            conn.setAutoCommit(false);
            try{
                int filasCarga;
                try(PreparedStatement stmtCarga = conn.prepareStatement(sqlCarga)){
                    stmtCarga.setString(1,carga.getDescripcion());
                    stmtCarga.setInt(2,carga.getPallets());
                    asignarDatosPropios(stmtCarga,carga,3);
                    stmtCarga.setInt(9,carga.getId());
                    filasCarga = stmtCarga.executeUpdate();
                }
                int filasAlm;
                try(PreparedStatement stmtAlm = conn.prepareStatement(sqlAlm)){
                    stmtAlm.setInt(1,carga.getDias());
                    stmtAlm.setString(2,carga.getEstado());
                    stmtAlm.setInt(3,carga.getId());
                    filasAlm = stmtAlm.executeUpdate();
                }
                conn.commit();
                return filasCarga > 0 || filasAlm > 0;
            }catch(SQLException e){
                conn.rollback();
                e.printStackTrace();
            }
        }catch(SQLException e){
            e.printStackTrace();
        }return false;
    }

    @Override
    public boolean eliminar(int id){
        String sql = "delete from cargas where id = ?";
        try(Connection conn = Conexion.getConexion();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1,id);
            return stmt.executeUpdate() > 0;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    private void asignarDatosPropios(PreparedStatement stmt, Carga carga, int inicio) throws SQLException{
        stmt.setNull(inicio,Types.INTEGER);
        stmt.setNull(inicio+1,Types.VARCHAR);
        stmt.setNull(inicio+2,Types.INTEGER);
        stmt.setNull(inicio+3,Types.VARCHAR);
        stmt.setNull(inicio+4,Types.INTEGER);
        stmt.setNull(inicio+5,Types.VARCHAR);

        if(carga instanceof CargaGeneral){
            CargaGeneral g = (CargaGeneral) carga;
            stmt.setInt(inicio,g.getPesoKg());
            stmt.setString(inicio+1,g.getEmbalaje());
        }else if(carga instanceof CargaRefrigerada){
            CargaRefrigerada r = (CargaRefrigerada) carga;
            stmt.setInt(inicio+2,r.getTemperatura());
            stmt.setString(inicio+3,r.getProducto());
        }else if(carga instanceof CargaPeligrosa){
            CargaPeligrosa p = (CargaPeligrosa) carga;
            stmt.setInt(inicio+4,p.getClaseRiesgo());
            stmt.setString(inicio+5,p.getVentilacion());
        }
    }
}
