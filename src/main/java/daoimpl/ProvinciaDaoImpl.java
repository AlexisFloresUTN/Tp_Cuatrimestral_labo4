package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.IProvinciaDao;
import entidades.Provincia;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class ProvinciaDaoImpl implements IProvinciaDao {

 private static final String LEER_TODAS = "SELECT ID_Provincia, Descripcion FROM Provincias ORDER BY Descripcion";
  private static final  String OBTENER_PROVINCIA_POR_ID = "SELECT ID_Provincia, Descripcion FROM Provincias WHERE ID_Provincia = ?";

 @Override
 public List<Provincia> readAllProv() {
     List<Provincia> lista = new ArrayList<>();
     try (
         Connection conexion = AdministradorDeConexiones.obtenerConexion();
         PreparedStatement stmt = conexion.prepareStatement(LEER_TODAS);
         ResultSet rs = stmt.executeQuery()
     ) {
         while (rs.next()) {
             Provincia prov = new Provincia();
             prov.setId(rs.getInt("ID_Provincia"));
             prov.setDescripcion(rs.getString("Descripcion"));
             lista.add(prov);
         }
     } catch (SQLException e) {
         throw new DataAccessException("Error al leer la lista de provincias.", e);
     }
     return lista;
 }



 @Override
 public Provincia obtenerProvinciaPorId(int id) {
     Provincia provincia = null;

     try (
         Connection conn = AdministradorDeConexiones.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(OBTENER_PROVINCIA_POR_ID)
     ) {
         stmt.setInt(1, id);

         try (ResultSet rs = stmt.executeQuery()) {
             if (rs.next()) {
                 provincia = new Provincia();
                 provincia.setId(rs.getInt("ID_Provincia"));
                 provincia.setDescripcion(rs.getString("Descripcion"));
             }
         }

     } catch (SQLException e) {
         throw new DataAccessException("Error al obtener la provincia con ID " + id, e);
     }

     return provincia;
 }



}