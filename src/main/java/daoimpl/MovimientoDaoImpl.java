package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.IMovimientoDao;
import entidades.Movimiento;
import entidades.ReporteDTO;
import entidades.TipoMovimiento;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class MovimientoDaoImpl implements IMovimientoDao {

	private static final String LEER_TODOS = "SELECT m.ID_Movimiento, m.ID_Cuenta, c.CBU, m.Fecha, m.Detalle, m.Importe, "
			+ "m.ID_TipoMovimiento, tm.Descripcion AS TipoMovimientoDescripcion FROM Movimientos m INNER JOIN Cuentas c "
			+ "ON m.ID_Cuenta = c.ID_Cuenta INNER JOIN TiposDeMovimiento tm ON m.ID_TipoMovimiento = tm.ID_TipoMovimiento "
			+ "ORDER BY m.Fecha DESC";

	private static final String LEER_POR_ID_CUENTA = "SELECT m.ID_Movimiento, m.ID_Cuenta, c.CBU, m.Fecha, m.Detalle, "
			+ "m.Importe, m.ID_TipoMovimiento, tm.Descripcion AS TipoMovimientoDescripcion FROM Movimientos m INNER JOIN "
			+ "Cuentas c ON m.ID_Cuenta = c.ID_Cuenta INNER JOIN TiposDeMovimiento tm ON m.ID_TipoMovimiento = "
			+ "tm.ID_TipoMovimiento WHERE m.ID_Cuenta = ? ORDER BY m.Fecha DESC";

	private static final String ACTUALIZAR_MOVIMIENTO = "UPDATE Movimientos SET Detalle = ?, Importe = ?, ID_TipoMovimiento "
			+ "= ? WHERE ID_Movimiento = ?";

	private static final String LEER_POR_ID = "SELECT m.ID_Movimiento, m.ID_Cuenta, c.CBU, m.Fecha, m.Detalle, m.Importe, "
			+ "m.ID_TipoMovimiento, tm.Descripcion AS TipoMovimientoDescripcion FROM Movimientos m INNER JOIN Cuentas c ON "
			+ "m.ID_Cuenta = c.ID_Cuenta INNER JOIN TiposDeMovimiento tm ON m.ID_TipoMovimiento = tm.ID_TipoMovimiento WHERE "
			+ "m.ID_Movimiento = ?";

	private static final String LEER_TIPOS = "SELECT ID_TipoMovimiento, Descripcion FROM TiposDeMovimiento ORDER BY "
			+ "Descripcion";

	private static final String LEER_POR_ID_CLIENTE = "SELECT m.ID_Movimiento, m.ID_Cuenta, c.CBU, m.Fecha, m.Detalle, "
			+ "m.Importe, m.ID_TipoMovimiento, tm.Descripcion AS TipoMovimientoDescripcion FROM Movimientos m INNER JOIN "
			+ "Cuentas c ON m.ID_Cuenta = c.ID_Cuenta INNER JOIN TiposDeMovimiento tm ON m.ID_TipoMovimiento = "
			+ "tm.ID_TipoMovimiento WHERE c.ID_Cliente = ? ORDER BY m.Fecha DESC";

	private static final String REPORTE_INGRESOS_EGRESOS = "SELECT "
			+ "   SUM(CASE WHEN Importe > 0 THEN Importe ELSE 0 END) AS TotalIngresos, "
			+ "   SUM(CASE WHEN Importe < 0 THEN Importe * -1 ELSE 0 END) AS TotalEgresos " + "FROM Movimientos "
			+ "WHERE Fecha BETWEEN ? AND ?";

	@Override
	public List<Movimiento> readAll() {
		List<Movimiento> lista = new ArrayList<>();
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_TODOS);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				Movimiento mov = new Movimiento();
				mov.setId(rs.getInt("ID_Movimiento"));
				mov.setIdCuenta(rs.getInt("ID_Cuenta"));
				mov.setFecha(rs.getTimestamp("Fecha"));
				mov.setDescripcion(rs.getString("Detalle"));
				mov.setMonto(rs.getBigDecimal("Importe"));

				TipoMovimiento tipoMov = new TipoMovimiento();
				tipoMov.setId(rs.getInt("ID_TipoMovimiento"));
				tipoMov.setDescripcion(rs.getString("TipoMovimientoDescripcion"));
				mov.setTipoMovimiento(tipoMov);
				lista.add(mov);
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al leer la lista de movimientos.", e);
		}

		return lista;
	}

	@Override
	public List<Movimiento> leerMovPorCuenta(int idCuenta) {
		List<Movimiento> lista = new ArrayList<>();

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_POR_ID_CUENTA)) {
			stmt.setInt(1, idCuenta);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Movimiento mov = new Movimiento();
					asignarDatosMovimiento(rs, mov);
					lista.add(mov);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al leer los movimientos de la cuenta.", e);
		}

		return lista;
	}

	@Override
	public boolean editarMovimiento(Movimiento movimiento) {
		int filasAfectadas = 0;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(ACTUALIZAR_MOVIMIENTO)) {
			stmt.setString(1, movimiento.getDescripcion());
			stmt.setBigDecimal(2, movimiento.getMonto());
			stmt.setInt(3, movimiento.getTipoMovimiento().getId());
			stmt.setInt(4, movimiento.getId());

			filasAfectadas = stmt.executeUpdate();

		} catch (SQLException e) {
			throw new DataAccessException("Error al actualizar el movimiento.", e);
		}
		return filasAfectadas == 1;
	}

	private void asignarDatosMovimiento(ResultSet rs, Movimiento mov) throws SQLException {
		mov.setId(rs.getInt("ID_Movimiento"));
		mov.setIdCuenta(rs.getInt("ID_Cuenta"));
		mov.setFecha(rs.getTimestamp("Fecha"));
		mov.setDescripcion(rs.getString("Detalle"));
		mov.setMonto(rs.getBigDecimal("Importe"));
		mov.setCBU(rs.getString("CBU"));
		TipoMovimiento tipoMov = new TipoMovimiento();
		tipoMov.setId(rs.getInt("ID_TipoMovimiento"));
		tipoMov.setDescripcion(rs.getString("TipoMovimientoDescripcion"));
		mov.setTipoMovimiento(tipoMov);
	}

	@Override
	public List<TipoMovimiento> readAllTMov() {
		List<TipoMovimiento> lista = new ArrayList<>();
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_TIPOS);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				TipoMovimiento tMov = new TipoMovimiento();
				tMov.setId(rs.getInt("ID_TipoMovimiento"));
				tMov.setDescripcion(rs.getString("Descripcion"));
				lista.add(tMov);
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al leer la lista de Tipos De Movimieento.", e);
		}
		return lista;
	}

	@Override
	public Movimiento buscarMovPorId(int idMovimiento) {
		Movimiento movimiento = null;
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_POR_ID)) {
			stmt.setInt(1, idMovimiento);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					movimiento = new Movimiento();
					asignarDatosMovimiento(rs, movimiento);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al buscar el movimiento por ID.", e);
		}
		return movimiento;
	}

	@Override
	public List<Movimiento> buscarMovPorIdCliente(int id) {
		List<Movimiento> lista = new ArrayList<>();

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_POR_ID_CLIENTE)) {
			stmt.setInt(1, id);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Movimiento mov = new Movimiento();
					asignarDatosMovimiento(rs, mov);
					lista.add(mov);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al leer los movimientos del cliente.", e);
		}

		return lista;
	}

	@Override
	public ReporteDTO generarReporteIngresosEgresos(String fechaDesde, String fechaHasta) {
		ReporteDTO reporte = new ReporteDTO();

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(REPORTE_INGRESOS_EGRESOS)) {

			stmt.setString(1, fechaDesde + " 00:00:00");
			stmt.setString(2, fechaHasta + " 23:59:59");

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					reporte.setTotalIngresos(rs.getBigDecimal("TotalIngresos"));
					reporte.setTotalEgresos(rs.getBigDecimal("TotalEgresos"));
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al generar el reporte de movimientos.", e);
		}

		return reporte;
	}

}
