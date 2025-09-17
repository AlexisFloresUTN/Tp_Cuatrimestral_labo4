package daoimpl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.ICuotaDao;
import entidades.Cuotas;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class CuotaDaoImpl implements ICuotaDao {

	private static final String VERIFICAR_EXISTENCIA = "SELECT COUNT(*) FROM Cuotas WHERE ID_Prestamo = ?";

	private static final String OBTENER_PROXIMA_PENDIENTE = "SELECT ID_Cuota, ID_Prestamo, NumeroCuota, MontoCuota, FechaPago, EstadoPago "
			+ "FROM Cuotas " + "WHERE ID_Prestamo = ? AND EstadoPago = 0 " + "ORDER BY NumeroCuota ASC LIMIT 1";

	private static final String OBTENER_PENDIENTES = "SELECT * FROM Cuotas WHERE ID_Prestamo = ? AND EstadoPago = 0";

	private static final String OBTENER_CUOTAS_POR_ID = "SELECT * FROM Cuotas WHERE ID_Prestamo = ?";

	@Override
	public boolean existenCuotasParaPrestamo(int idPrestamo) {
		int cantidad = 0;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(VERIFICAR_EXISTENCIA)) {
			stmt.setInt(1, idPrestamo);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cantidad = rs.getInt(1);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al verificar la existencia de cuotas para el préstamo.", e);
		}

		return cantidad > 0;
	}

	@Override
	public Cuotas obtenerProximaCuotaPendiente(int idPrestamo) {
		Cuotas cuota = null;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_PROXIMA_PENDIENTE)) {
			stmt.setInt(1, idPrestamo);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					cuota = new Cuotas();
					cuota.setIdCuota(rs.getInt("ID_Cuota"));
					cuota.setIdPrestamo(rs.getInt("ID_Prestamo"));
					cuota.setNumeroCuota(rs.getInt("NumeroCuota"));
					cuota.setMontoCuota(rs.getBigDecimal("MontoCuota"));
					cuota.setFechaPago(rs.getDate("FechaPago"));
					cuota.setEstadoPago(rs.getBoolean("EstadoPago"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al buscar la próxima cuota pendiente.", e);
		}

		return cuota;
	}

	@Override
	public List<Cuotas> obtenerCuotasPendientes(int idPrestamo) {
		List<Cuotas> lista = new ArrayList<>();
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_PENDIENTES)) {
			stmt.setInt(1, idPrestamo);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Cuotas cuota = new Cuotas();
					cuota.setIdCuota(rs.getInt("ID_Cuota"));
					cuota.setIdPrestamo(rs.getInt("ID_Prestamo"));
					cuota.setNumeroCuota(rs.getInt("NumeroCuota"));
					cuota.setMontoCuota(rs.getBigDecimal("MontoCuota"));
					cuota.setFechaPago(rs.getDate("FechaPago"));
					cuota.setEstadoPago(rs.getBoolean("EstadoPago"));
					lista.add(cuota);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener las cuotas pendientes del préstamo.", e);
		}
		return lista;
	}

	@Override
	public List<Cuotas> obtenerCuotasPorId(int idPrestamo) {
		List<Cuotas> lista = new ArrayList<>();
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(OBTENER_CUOTAS_POR_ID)) {
			stmt.setInt(1, idPrestamo);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Cuotas cuota = new Cuotas();
					cuota.setIdCuota(rs.getInt("ID_Cuota"));
					cuota.setIdPrestamo(rs.getInt("ID_Prestamo"));
					cuota.setNumeroCuota(rs.getInt("NumeroCuota"));
					cuota.setMontoCuota(rs.getBigDecimal("MontoCuota"));
					cuota.setFechaPago(rs.getDate("FechaPago"));
					cuota.setEstadoPago(rs.getBoolean("EstadoPago"));
					lista.add(cuota);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al obtener las cuotas pendientes del préstamo.", e);
		}
		return lista;
	}

	@Override
	public boolean ejecutarSPPagarCuota(int idCuota, int idCuentaDebito) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				CallableStatement stmt = conexion.prepareCall("{CALL sp_PagarCuota(?, ?)}")) {

			stmt.setInt(1, idCuota);
			stmt.setInt(2, idCuentaDebito);

			stmt.execute();
			return true;
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DataAccessException(e.getMessage(), e);
		}
	}

}