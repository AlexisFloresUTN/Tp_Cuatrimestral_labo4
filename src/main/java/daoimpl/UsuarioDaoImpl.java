package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import dao.ITipoUsuarioDao;
import dao.IUsuarioDao;
import entidades.TipoUsuario;
import entidades.Usuario;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class UsuarioDaoImpl implements IUsuarioDao {

	private static final String INSERTAR = "INSERT INTO Usuarios (NombreUsuario, Pass, ID_TipoUsuario, Estado) VALUES (?, ?, ?, ?)";
	private static final String USUARIO_VALIDO = "SELECT COUNT(*) FROM Usuarios WHERE NombreUsuario = ? AND Pass = ?";
	private static final String BUSCAR_TIPO_POR_ID = "SELECT ID_TipoUsuario FROM Usuarios WHERE NombreUsuario = ?";
	private static final String BUSCAR_ID_POR_NOMBRE_USUARIO = "SELECT ID_Usuario FROM Usuarios WHERE NombreUsuario = ?";
	private static final String BUSCAR_USUARIO_POR_NOMBRE = "SELECT ID_Usuario, NombreUsuario, Pass, ID_TipoUsuario, Estado FROM Usuarios WHERE NombreUsuario = ?";
	@SuppressWarnings("unused")
	private static final String OBTENER_ESTADO = "SELECT Estado FROM Usuarios WHERE NombreUsuario = ?";
	private static final String OBTENER_POR_ID = "SELECT u.ID_Usuario, u.NombreUsuario, u.Pass, u.Estado, t.ID_TipoUsuario, t.Descripcion AS TipoDescripcion FROM Usuarios u JOIN TiposDeUsuario t ON u.ID_TipoUsuario = t.ID_TipoUsuario WHERE u.ID_Usuario = ?";
	private static final String OBTENER_POR_CREDENCIALES = "SELECT * FROM Usuarios WHERE NombreUsuario = ? AND Pass = ? AND Estado = 1";
	private static final String OBTENER_POR_IDCLIENTE = "SELECT u.ID_Usuario, u.NombreUsuario, u.Pass, u.Estado, t.ID_TipoUsuario, t.Descripcion AS TipoDescripcion FROM Usuarios u JOIN TiposDeUsuario t ON u.ID_TipoUsuario = t.ID_TipoUsuario WHERE u.ID_Cliente = ?";

	private final ITipoUsuarioDao tipoUsuarioDao = new TipoUsuarioDaoImpl();

	@Override
	public int insertarYDevolverId(Usuario usuario) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(INSERTAR, Statement.RETURN_GENERATED_KEYS)) {

			stmt.setString(1, usuario.getNombreUsuario());
			stmt.setString(2, usuario.getContraseña());
			stmt.setInt(3, usuario.getTipoUsuario().getId());
			stmt.setBoolean(4, usuario.getEstado());

			int filas = stmt.executeUpdate();

			if (filas == 0) {
				throw new SQLException("No se pudo insertar el usuario, ninguna fila afectada.");
			}

			try (ResultSet rs = stmt.getGeneratedKeys()) {
				if (rs.next()) {
					return rs.getInt(1);
				} else {
					throw new SQLException("No se obtuvo el ID generado.");
				}
			}

		} catch (SQLException e) {
			throw new DataAccessException("Error al insertar y obtener el ID del usuario.", e);
		}
	}

	@Override
	public boolean existe(String nombreUsuario, String pass) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(USUARIO_VALIDO)) {
			stmt.setString(1, nombreUsuario);
			stmt.setString(2, pass);
			try (ResultSet rs = stmt.executeQuery()) {
				return rs.next() && rs.getInt(1) > 0;
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al verificar la existencia del usuario.", e);
		}
	}

	@Override
	public boolean update(Usuario usuario) {
		return false;
	}

	@Override
	public Usuario obtenerUsuarioPorNombre(String nombreUsuario) {
		Usuario usuario = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(BUSCAR_USUARIO_POR_NOMBRE)) {
			stmt.setString(1, nombreUsuario);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					usuario = new Usuario();
					usuario.setId(rs.getInt("ID_Usuario"));
					usuario.setNombreUsuario(rs.getString("NombreUsuario"));
					usuario.setContraseña(rs.getString("Pass"));
					int idTipo = rs.getInt("ID_TipoUsuario");
					TipoUsuario tipoUsuario = tipoUsuarioDao.obtenerTipoUsuarioPorId(idTipo);
					usuario.setTipoUsuario(tipoUsuario);
					usuario.setEstado(rs.getBoolean("Estado"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener el usuario por nombre.", e);
		}
		return usuario;
	}

	@Override
	public String obtenerTipoUsuario(String nombreUsuario) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(BUSCAR_TIPO_POR_ID)) {
			stmt.setString(1, nombreUsuario);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return String.valueOf(rs.getInt("ID_TipoUsuario"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener el tipo de usuario.", e);
		}
		return null;
	}

	@Override
	public int obtenerIdUsuario(String nombreUsuario) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(BUSCAR_ID_POR_NOMBRE_USUARIO)) {
			stmt.setString(1, nombreUsuario);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt("ID_Usuario");
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener el ID del usuario.", e);
		}
		return -1;
	}

	@Override
	public Usuario obtenerUsuarioPorId(int id) {
		Usuario usuario = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_POR_ID)) {
			stmt.setInt(1, id);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					usuario = new Usuario();
					usuario.setId(rs.getInt("ID_Usuario"));
					usuario.setNombreUsuario(rs.getString("NombreUsuario"));
					usuario.setContraseña(rs.getString("Pass"));
					TipoUsuario tipoUsuario = new TipoUsuario();
					tipoUsuario.setId(rs.getInt("ID_TipoUsuario"));
					tipoUsuario.setDescripcion(rs.getString("TipoDescripcion"));
					usuario.setTipoUsuario(tipoUsuario);
					usuario.setEstado(rs.getBoolean("Estado"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener el usuario con ID " + id, e);
		}
		return usuario;
	}

	@Override
	public Usuario obtenerUsuarioPorIdCliente(int id) {
		Usuario usuario = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_POR_IDCLIENTE)) {
			stmt.setInt(1, id);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					usuario = new Usuario();
					usuario.setId(rs.getInt("ID_Usuario"));
					usuario.setNombreUsuario(rs.getString("NombreUsuario"));
					usuario.setContraseña(rs.getString("Pass"));
					TipoUsuario tipoUsuario = new TipoUsuario();
					tipoUsuario.setId(rs.getInt("ID_TipoUsuario"));
					tipoUsuario.setDescripcion(rs.getString("TipoDescripcion"));
					usuario.setTipoUsuario(tipoUsuario);
					usuario.setEstado(rs.getBoolean("Estado"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener el usuario con ID " + id, e);
		}
		return usuario;
	}

	@Override
	public Usuario obtenerUsuarioPorCredenciales(String nombreUsuario, String password) {
		Usuario usuario = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_POR_CREDENCIALES)) {
			stmt.setString(1, nombreUsuario);
			stmt.setString(2, password);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					usuario = new Usuario();
					usuario.setId(rs.getInt("ID_Usuario"));
					usuario.setNombreUsuario(rs.getString("NombreUsuario"));
					usuario.setContraseña(rs.getString("Pass"));
					TipoUsuario tipoUsuario = tipoUsuarioDao.obtenerTipoUsuarioPorId(rs.getInt("ID_TipoUsuario"));
					usuario.setTipoUsuario(tipoUsuario);
					usuario.setEstado(rs.getBoolean("Estado"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener usuario por credenciales.", e);
		}
		return usuario;
	}

	@Override
	public boolean insert(Usuario usuario) {
		return false;
	}

	@Override
	public boolean verificarContrasena(int id, String pass) {

		boolean esValida = false;

		String sql = "SELECT Pass FROM Usuarios WHERE ID_Usuario = ?";

		try (Connection conn = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setInt(1, id);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					String contrasenaBD = rs.getString("contrasena");
					esValida = pass.equals(contrasenaBD);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return esValida;
	}

	@Override
	public boolean actualizarContrasena(int id, String passNueva) {
		String sql = "UPDATE Usuarios SET Pass = ? WHERE ID_Usuario = ?";

		try (Connection conn = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, passNueva);
			stmt.setInt(2, id);

			int filasAfectadas = stmt.executeUpdate();
			return filasAfectadas > 0;

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
}
