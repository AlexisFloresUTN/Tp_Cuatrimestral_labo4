package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.ILocalidadDao;
import entidades.Localidad;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class LocalidadDaoImpl implements ILocalidadDao {

 private static final String LEER_TODAS = "SELECT ID_Localidad, Descripcion FROM Localidades ORDER BY Descripcion";
 private static final String OBTENER_POR_ID = "SELECT ID_Localidad, Descripcion FROM Localidades WHERE ID_Localidad = ?";





 @Override
 public List<Localidad> readAllLoc() {
     List<Localidad> lista = new ArrayList<>();
     try (
         Connection conexion = AdministradorDeConexiones.obtenerConexion();
         PreparedStatement stmt = conexion.prepareStatement(LEER_TODAS);
         ResultSet rs = stmt.executeQuery()
     ) {
         while (rs.next()) {
             Localidad loc = new Localidad();
             loc.setId(rs.getInt("ID_Localidad"));
             loc.setDescripcion(rs.getString("Descripcion"));
             lista.add(loc);
         }
     } catch (SQLException e) {
         throw new DataAccessException("Error al leer la lista de localidades.", e);
     }
     return lista;
 }



 @Override
 public Localidad obtenerLocalidadPorId(int id) {
     Localidad localidad = null;

     try (
         Connection conn = AdministradorDeConexiones.obtenerConexion();
         PreparedStatement stmt = conn.prepareStatement(OBTENER_POR_ID)
     ) {
         stmt.setInt(1, id);

         try (ResultSet rs = stmt.executeQuery()) {
             if (rs.next()) {
                 localidad = new Localidad();
                 localidad.setId(rs.getInt("ID_Localidad"));
                 localidad.setDescripcion(rs.getString("Descripcion"));
             }
         }

     } catch (SQLException e) {
         throw new DataAccessException("Error al obtener la localidad con ID " + id, e);
     }

     return localidad;
 }




}