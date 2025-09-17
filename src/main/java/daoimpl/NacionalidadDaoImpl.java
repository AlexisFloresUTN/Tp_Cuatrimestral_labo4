package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.INacionalidadDao;
import entidades.Nacionalidad;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class NacionalidadDaoImpl implements INacionalidadDao {

    private static final String LEER_TODAS = "SELECT ID_Nacionalidad, Descripcion FROM Nacionalidades ORDER BY Descripcion";
    private static final String OBTENER_POR_ID = "SELECT ID_Nacionalidad, Descripcion FROM Nacionalidades WHERE ID_Nacionalidad = ?";

    @Override
    public List<Nacionalidad> readAllNac() {
        List<Nacionalidad> lista = new ArrayList<>();
        try (
            Connection conexion = AdministradorDeConexiones.obtenerConexion();
            PreparedStatement stmt = conexion.prepareStatement(LEER_TODAS);
            ResultSet rs = stmt.executeQuery()
        ) {
            while (rs.next()) {
                Nacionalidad nac = new Nacionalidad();
                nac.setId(rs.getInt("ID_Nacionalidad"));
                nac.setDescripcion(rs.getString("Descripcion"));
                lista.add(nac);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al leer la lista de nacionalidades.", e);
        }
        return lista;
    }



    @Override
    public Nacionalidad obtenerNacionalidadPorId(int id) {
        Nacionalidad nacionalidad = null;

        try (
            Connection conn = AdministradorDeConexiones.obtenerConexion();
            PreparedStatement stmt = conn.prepareStatement(OBTENER_POR_ID)
        ) {
            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    nacionalidad = new Nacionalidad();
                    nacionalidad.setId(rs.getInt("ID_Nacionalidad"));
                    nacionalidad.setDescripcion(rs.getString("Descripcion"));
                }
            }

        } catch (SQLException e) {
            throw new DataAccessException("Error al obtener la nacionalidad con ID " + id, e);
        }

        return nacionalidad;
    }


}