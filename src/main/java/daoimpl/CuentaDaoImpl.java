package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.IClienteDao;
import dao.ICuentaDao;
import dao.ITipoCuentaDao;
import entidades.Cuenta;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class CuentaDaoImpl implements ICuentaDao {

	private static final String LEER_TODAS_LAS_CUENTAS = "SELECT ID_Cuenta, ID_Cliente, ID_TipoCuenta, NumeroCuenta, CBU, Saldo, Estado, FechaCreacion FROM Cuentas";
	private static final String INSERTAR = "INSERT INTO Cuentas (ID_Cliente, ID_TipoCuenta, CBU, NumeroCuenta, FechaCreacion, Saldo, Estado) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?)";
	private static final String OBTENER_CUENTA_POR_ID = "SELECT * FROM Cuentas WHERE ID_Cuenta = ?";
	private static final String OBTENER_CUENTA_POR_CBU = "SELECT * FROM Cuentas WHERE CBU = ?";

	private static final String ACTUALIZAR = "UPDATE Cuentas SET ID_TipoCuenta = ?, CBU = ?, Saldo = ?, Estado = ? WHERE ID_Cuenta = ?";
	private static final String DAR_BAJA_CUENTA = "UPDATE cuentas SET Estado = 0 WHERE ID_Cuenta = ?";
	private static final String DAR_ALTA_CUENTA = "UPDATE cuentas SET Estado = 1 WHERE ID_Cuenta = ?";

	private static final String LEER_POR_ID_CLIENTE = "SELECT ID_Cuenta, ID_Cliente, ID_TipoCuenta, NumeroCuenta, CBU, Saldo, Estado, FechaCreacion FROM Cuentas WHERE ID_Cliente = ?";

	private final IClienteDao clienteDao = new ClienteDaoImpl();
	private final ITipoCuentaDao tipoCuentaDao = new TipoCuentaDaoImpl();

	@Override
	public List<Cuenta> readAll() {
		List<Cuenta> cuentas = new ArrayList<>();

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_TODAS_LAS_CUENTAS);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				Cuenta cuenta = new Cuenta();
				cuenta.setId(rs.getInt("ID_Cuenta"));
				cuenta.setCliente(clienteDao.obtenerClientePorId(rs.getInt("ID_Cliente")));
				cuenta.setTipoCuenta(tipoCuentaDao.ObtenerTipoCuentaPorId(rs.getInt("ID_TipoCuenta")));
				cuenta.setNumeroCuenta(rs.getString("NumeroCuenta"));
				cuenta.setCBU(rs.getString("CBU"));
				cuenta.setSaldo(rs.getBigDecimal("Saldo"));
				cuenta.setEstado(rs.getBoolean("Estado"));
				cuenta.setFechaCreacion(rs.getDate("FechaCreacion"));
				cuentas.add(cuenta);
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al consultar la lista de cuentas en la base de datos.", e);
		}

		return cuentas;
	}

	@Override
	public boolean insert(Cuenta cuenta) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(INSERTAR)) {
			stmt.setInt(1, cuenta.getCliente().getId());
			stmt.setInt(2, cuenta.getTipoCuenta().getId());
			stmt.setString(3, cuenta.getCBU());
			stmt.setString(4, cuenta.getNumeroCuenta());
			stmt.setTimestamp(5, new java.sql.Timestamp(cuenta.getFechaCreacion().getTime()));
			stmt.setBigDecimal(6, cuenta.getSaldo());
			stmt.setBoolean(7, cuenta.getEstado());

			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new DataAccessException("Error al insertar la nueva cuenta.", e);
		}
	}

	@Override
	public Cuenta obtenerCuentaPorId(int id) {
		Cuenta cuenta = null;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_CUENTA_POR_ID)) {
			stmt.setInt(1, id);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cuenta = new Cuenta();
					cuenta.setId(rs.getInt("ID_Cuenta"));
					cuenta.setCliente(clienteDao.obtenerClientePorId(rs.getInt("ID_Cliente")));
					cuenta.setTipoCuenta(tipoCuentaDao.ObtenerTipoCuentaPorId(rs.getInt("ID_TipoCuenta")));
					cuenta.setNumeroCuenta(rs.getString("NumeroCuenta"));
					cuenta.setCBU(rs.getString("CBU"));
					cuenta.setSaldo(rs.getBigDecimal("Saldo"));
					cuenta.setEstado(rs.getBoolean("Estado"));
					cuenta.setFechaCreacion(rs.getTimestamp("FechaCreacion"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener cuenta por ID.", e);
		}

		return cuenta;
	}

	@Override
	public List<Cuenta> CuentasPorCliente(int idCliente) {
		List<Cuenta> cuentas = new ArrayList<>();

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_POR_ID_CLIENTE)) {
			stmt.setInt(1, idCliente);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Cuenta cuenta = new Cuenta();
					cuenta.setId(rs.getInt("ID_Cuenta"));
					cuenta.setCliente(clienteDao.obtenerClientePorId(rs.getInt("ID_Cliente")));
					cuenta.setTipoCuenta(tipoCuentaDao.ObtenerTipoCuentaPorId(rs.getInt("ID_TipoCuenta")));
					cuenta.setNumeroCuenta(rs.getString("NumeroCuenta"));
					cuenta.setCBU(rs.getString("CBU"));
					cuenta.setSaldo(rs.getBigDecimal("Saldo"));
					cuenta.setEstado(rs.getBoolean("Estado"));
					cuenta.setFechaCreacion(rs.getTimestamp("FechaCreacion"));
					cuentas.add(cuenta);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al leer las cuentas del cliente.", e);
		}

		return cuentas;
	}

	@Override
	public boolean darBajaCuenta(int idCuenta) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(DAR_BAJA_CUENTA)) {
			stmt.setInt(1, idCuenta);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new DataAccessException("Error al dar de baja la cuenta.", e);
		}
	}

	@Override
	public boolean activarCuenta(int idCuenta) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(DAR_ALTA_CUENTA)) {
			stmt.setInt(1, idCuenta);
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new DataAccessException("Error al activar la cuenta.", e);
		}
	}

	@Override
	public boolean update(Cuenta cuenta) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(ACTUALIZAR)) {
			stmt.setInt(1, cuenta.getTipoCuenta().getId());
			stmt.setString(2, cuenta.getCBU());
			stmt.setBigDecimal(3, cuenta.getSaldo());
			stmt.setBoolean(4, cuenta.getEstado());
			stmt.setInt(5, cuenta.getId());
			return stmt.executeUpdate() > 0;
		} catch (SQLException e) {
			throw new DataAccessException("Error al actualizar la cuenta.", e);
		}
	}

	@Override
	public Cuenta obtenerCuentaPorCbu(String cbu) {

		Cuenta cuenta = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_CUENTA_POR_CBU)) {
			stmt.setString(1, cbu);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cuenta = new Cuenta();
					cuenta.setId(rs.getInt("ID_Cuenta"));
					cuenta.setCliente(clienteDao.obtenerClientePorId(rs.getInt("ID_Cliente")));
					cuenta.setTipoCuenta(tipoCuentaDao.ObtenerTipoCuentaPorId(rs.getInt("ID_TipoCuenta")));
					cuenta.setNumeroCuenta(rs.getString("NumeroCuenta"));
					cuenta.setCBU(rs.getString("CBU"));

					cuenta.setSaldo(rs.getBigDecimal("Saldo"));

					cuenta.setEstado(rs.getBoolean("Estado"));
					cuenta.setFechaCreacion(rs.getTimestamp("FechaCreacion"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener cuenta por ID.", e);
		}

		return cuenta;

	}

}
