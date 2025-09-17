package daoimpl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.IClienteDao;
import dao.IGeneroDao;
import dao.ILocalidadDao;
import dao.INacionalidadDao;
import dao.IProvinciaDao;
import dao.IUsuarioDao;
import entidades.Cliente;
import entidades.ReporteClientesActivosDTO;
import entidades.Usuario;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class ClienteDaoImpl implements IClienteDao {

	// QUERYS

	private static final String LEER_TODO = "SELECT * FROM clientes";

	private static final String OBTENER_POR_ID_CLIENTE = "SELECT * FROM clientes WHERE ID_Cliente = ?";

	private static final String OBTENER_POR_ID_USUARIO = "SELECT * FROM clientes WHERE ID_Usuario = ?";

	private static final String INSERTAR = "INSERT INTO Clientes (DNI, CUIL, Nombre, Apellido, ID_Genero, "
			+ "ID_Nacionalidad, FechaNac, ID_Localidad, ID_Provincia, Correo, Telefono, Estado, ID_Usuario) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	private final String OBTENER_CLIENTE_POR_ID_CUENTA = "SELECT c.* FROM Clientes c "
			+ "INNER JOIN Cuentas cu ON cu.ID_Cliente = c.ID_Cliente " + "WHERE cu.ID_Cuenta = ?";

	private static final String ACTUALIZAR = "UPDATE Clientes SET DNI = ?, CUIL = ?, Nombre = ?, Apellido = ?, "
			+ "ID_Genero = ?, ID_Nacionalidad = ?, FechaNac = ?, ID_Localidad = ?, ID_Provincia = ?, Correo = ?, "
			+ "Telefono = ?, Estado = ? " + "WHERE ID_Cliente = ?";

	private static final String BAJA_LOGICA = "UPDATE Clientes SET Estado = 0 WHERE ID_Cliente = ?";

	private static final String ALTA_LOGICA = "UPDATE Clientes SET Estado = 1 WHERE ID_Cliente = ?";

	private static final String BUSCAR_POR_DNI_Y_CORREO = "SELECT * FROM Clientes WHERE DNI = ? AND Correo = ?";

	private static final String REPORTE_CLIENTES_ACTIVOS = "SELECT (CASE WHEN Estado = 1 THEN 'Activos' ELSE 'Inactivos' END) AS EstadoCliente, COUNT(*) AS Cantidad "
			+ "FROM Clientes GROUP BY Estado";

	private IUsuarioDao usuarioDao;
	private IGeneroDao generoDao = new GeneroDaoImpl();
	private INacionalidadDao nacionalidadDao;
	private ILocalidadDao localidadDao;
	private IProvinciaDao provinciaDao;

	public ClienteDaoImpl() {

		usuarioDao = new UsuarioDaoImpl();
		provinciaDao = new ProvinciaDaoImpl();
		localidadDao = new LocalidadDaoImpl();
		nacionalidadDao = new NacionalidadDaoImpl();
	}

	@Override
	public List<Cliente> readAll() {
		List<Cliente> lista = new ArrayList<>();
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_TODO);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				lista.add(mapearCliente(rs));
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al leer todos los clientes.", e);
		}
		return lista;
	}

	@Override
	public Cliente obtenerClientePorId(int idCliente) {
		Cliente cliente = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_POR_ID_CLIENTE)) {
			stmt.setInt(1, idCliente);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cliente = mapearCliente(rs);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener cliente por ID de cliente.", e);
		}
		return cliente;
	}

	@Override
	public Cliente obtenerClientePorIdUsuario(int idUsuario) {
		Cliente cliente = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_POR_ID_USUARIO)) {
			stmt.setInt(1, idUsuario);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cliente = mapearCliente(rs);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener cliente por ID de usuario.", e);
		}
		return cliente;
	}

	private Cliente mapearCliente(ResultSet rs) throws SQLException {
		Cliente cliente = new Cliente();
		cliente.setId(rs.getInt("ID_Cliente"));
		cliente.setUsuario(usuarioDao.obtenerUsuarioPorId(rs.getInt("ID_usuario")));
		cliente.setDni(rs.getString("DNI"));
		cliente.setCuil(rs.getString("CUIL"));
		cliente.setNombre(rs.getString("Nombre"));
		cliente.setApellido(rs.getString("Apellido"));
		cliente.setGenero(generoDao.obtenerGeneroPorId(rs.getInt("ID_Genero")));
		cliente.setNacionalidad(nacionalidadDao.obtenerNacionalidadPorId(rs.getInt("ID_Nacionalidad")));
		cliente.setFechaNacimiento(rs.getDate("FechaNac"));
		cliente.setLocalidad(localidadDao.obtenerLocalidadPorId(rs.getInt("ID_Localidad")));
		cliente.setProvincia(provinciaDao.obtenerProvinciaPorId(rs.getInt("ID_Provincia")));
		cliente.setMail(rs.getString("Correo"));
		cliente.setTelefono(rs.getString("Telefono"));
		cliente.setEstado(rs.getBoolean("Estado"));
		return cliente;
	}

	@Override
	public boolean insert(Cliente cliente) {
		int UsuarioId = usuarioDao.obtenerIdUsuario(cliente.getDni());

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(INSERTAR)) {
			stmt.setString(1, cliente.getDni());
			stmt.setString(2, cliente.getCuil());
			stmt.setString(3, cliente.getNombre());
			stmt.setString(4, cliente.getApellido());
			stmt.setInt(5, cliente.getGenero().getId());
			stmt.setInt(6, cliente.getNacionalidad().getId());
			stmt.setDate(7, new java.sql.Date(cliente.getFechaNacimiento().getTime()));
			stmt.setInt(8, cliente.getLocalidad().getId());
			stmt.setInt(9, cliente.getProvincia().getId());
			stmt.setString(10, cliente.getMail());
			stmt.setString(11, cliente.getTelefono());
			stmt.setBoolean(12, cliente.getEstado());
			stmt.setInt(13, UsuarioId);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new DataAccessException("Error al insertar el Cliente.", e);
		}
	}

	@Override
	public Cliente obtenerClientePorIdCuenta(int idCuenta) {
		Cliente cliente = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_CLIENTE_POR_ID_CUENTA)) {
			stmt.setInt(1, idCuenta);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cliente = mapearCliente(rs);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener cliente por ID de cuenta.", e);
		}
		return cliente;
	}

	@Override
	public boolean update(Cliente cliente) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(ACTUALIZAR)) {
			stmt.setString(1, cliente.getDni());
			stmt.setString(2, cliente.getCuil());
			stmt.setString(3, cliente.getNombre());
			stmt.setString(4, cliente.getApellido());
			stmt.setInt(5, cliente.getGenero().getId());
			stmt.setInt(6, cliente.getNacionalidad().getId());
			stmt.setDate(7, new java.sql.Date(cliente.getFechaNacimiento().getTime()));
			stmt.setInt(8, cliente.getLocalidad().getId());
			stmt.setInt(9, cliente.getProvincia().getId());
			stmt.setString(10, cliente.getMail());
			stmt.setString(11, cliente.getTelefono());
			stmt.setBoolean(12, cliente.getEstado());
			stmt.setInt(13, cliente.getId());

			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new DataAccessException("Error al actualizar el cliente.", e);
		}
	}

	@Override
	public boolean bajaLogica(int idCliente) {
		int filasAfectadas = 0;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(BAJA_LOGICA)) {
			stmt.setInt(1, idCliente);

			filasAfectadas = stmt.executeUpdate();

		} catch (SQLException e) {
			throw new DataAccessException("Error al dar de baja lógica al cliente.", e);
		}
		return filasAfectadas == 1;
	}

	@Override
	public boolean altaLogica(int idCliente) {
		int filasAfectadas = 0;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(ALTA_LOGICA)) {
			stmt.setInt(1, idCliente);

			filasAfectadas = stmt.executeUpdate();

		} catch (SQLException e) {
			throw new DataAccessException("Error al dar de baja lógica al cliente.", e);
		}
		return filasAfectadas == 1;
	}

	@Override
	public boolean insertarClienteYUsuario(Cliente cliente, Usuario usuario) {
		final String PROCEDIMIENTO = "{CALL InsertarUsuarioYCliente(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				CallableStatement stmt = conexion.prepareCall(PROCEDIMIENTO)) {

			stmt.setString(1, usuario.getNombreUsuario());
			stmt.setString(2, usuario.getContraseña());
			stmt.setInt(3, usuario.getTipoUsuario().getId());
			stmt.setBoolean(4, usuario.getEstado());

			stmt.setString(5, cliente.getDni());
			stmt.setString(6, cliente.getCuil());
			stmt.setString(7, cliente.getNombre());
			stmt.setString(8, cliente.getApellido());
			stmt.setDate(9, new java.sql.Date(cliente.getFechaNacimiento().getTime()));
			stmt.setInt(10, cliente.getGenero().getId());
			stmt.setInt(11, cliente.getNacionalidad().getId());
			stmt.setInt(12, cliente.getLocalidad().getId());
			stmt.setInt(13, cliente.getProvincia().getId());
			stmt.setString(14, cliente.getMail());
			stmt.setString(15, cliente.getTelefono());
			stmt.setBoolean(16, true);

			stmt.execute();
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
			throw new DataAccessException("Error al insertar usuario y cliente.", e);
		}
	}

	@Override
	public Cliente buscarPorDniYCorreo(String dni, String correo) {
		Cliente cliente = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(BUSCAR_POR_DNI_Y_CORREO)) {
			stmt.setString(1, dni);
			stmt.setString(2, correo);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cliente = new Cliente();
					cliente = mapearCliente(rs);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al buscar cliente por DNI y correo.", e);
		}
		return cliente;
	}

	@Override
	public boolean actualizarDatosContacto(Cliente cliente) {
		boolean exito = false;
		Connection conn = null;
		PreparedStatement stmt = null;

		try {
			conn = AdministradorDeConexiones.obtenerConexion();
			String query = "UPDATE Clientes SET Correo = ?, Telefono = ? WHERE ID_Cliente = ?";
			stmt = conn.prepareStatement(query);
			stmt.setString(1, cliente.getMail());
			stmt.setString(2, cliente.getTelefono());
			stmt.setInt(3, cliente.getId());

			exito = stmt.executeUpdate() > 0;
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (stmt != null) {
					stmt.close();
				}
				if (conn != null) {
					conn.close();
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		return exito;
	}

	@Override
	public List<ReporteClientesActivosDTO> generarReporteClientesActivos() {
		List<ReporteClientesActivosDTO> lista = new ArrayList<>();

		try (Connection con = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = con.prepareStatement(REPORTE_CLIENTES_ACTIVOS);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				ReporteClientesActivosDTO dto = new ReporteClientesActivosDTO();
				dto.setEstado(rs.getString("EstadoCliente"));
				dto.setCantidad(rs.getInt("Cantidad"));
				lista.add(dto);
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al generar el reporte de clientes activos.", e);
		}

		return lista;
	}
}
