package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import dao.ITipoUsuarioDao;
import entidades.TipoUsuario;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class TipoUsuarioDaoImpl implements ITipoUsuarioDao {

    private static final String OBTENER_TIPO_USUARIO_POR_ID =
        "SELECT ID_TipoUsuario, Descripcion FROM TiposDeUsuario WHERE ID_TipoUsuario = ?";

    @Override
    public TipoUsuario obtenerTipoUsuarioPorId(int id) {
        TipoUsuario tipoUsuario = null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = AdministradorDeConexiones.obtenerConexion();
            stmt = conn.prepareStatement(OBTENER_TIPO_USUARIO_POR_ID);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                tipoUsuario = new TipoUsuario();
                tipoUsuario.setId(rs.getInt("ID_TipoUsuario"));
                tipoUsuario.setDescripcion(rs.getString("Descripcion"));
            }

        } catch (SQLException e) {
            throw new DataAccessException("Error al obtener el tipo de usuario por ID.", e);
        } finally {
            try {
                if (rs != null) {
					rs.close();
				}
                if (stmt != null) {
					stmt.close();
				}
                if (conn != null) {
					conn.close();
				}
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return tipoUsuario;
    }
}
