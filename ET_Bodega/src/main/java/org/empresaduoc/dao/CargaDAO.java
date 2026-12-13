package org.empresaduoc.dao;

public class CargaDAO {
  List<Carga> listarTodas();
    boolean existeCodigo(String codigo);
    boolean insertar(Carga carga);
    boolean actualizar(Carga carga);
    boolean eliminar(int id);
}
