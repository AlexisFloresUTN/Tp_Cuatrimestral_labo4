package daoimpl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.IPrestamoDao;
import entidades.Prestamo;
import entidades.ReporteEstadoPrestamosDTO;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class PrestamoDaoImpl implements IPrestamoDao {

	private static final String LEER_TODOS = "SELECT " + "    ID_Prestamo, " + "    ID_Cliente, " + "    ID_Cuenta, "
			+ "    FechaSolicitud, " + "    ImportePedido, " + "    ImporteAPagar, " + "    PlazoMeses, "
			+ "    MontoPorCuota, " + "    CantidadCuotas, " + "    EstadoAutorizacion, " + "    Estado " + "FROM "
			+ "    Prestamos " + "ORDER BY " + "    FechaSolicitud DESC";

	private static final String BUSCAR_POR_ID = "SELECT ID_Prestamo, ID_Cliente, ID_Cuenta, FechaSolicitud, "
			+ "ImportePedido, ImporteAPagar, PlazoMeses, MontoPorCuota, CantidadCuotas, EstadoAutorizacion, "
			+ "Estado FROM Prestamos WHERE ID_Prestamo = ?";

	private static final String ACTUALIZAR_PRESTAMO = "UPDATE Prestamos SET " + "ImporteAPagar = ?, "
			+ "PlazoMeses = ?, " + "MontoPorCuota = ?, " + "EstadoAutorizacion = ? " + "WHERE ID_Prestamo = ?";

	private static final String LEER_POR_CLIENTE = "SELECT " + "    ID_Prestamo, " + "    ID_Cliente, "
			+ "    ID_Cuenta, " + "    FechaSolicitud, " + "    ImportePedido, " + "    ImporteAPagar, "
			+ "    PlazoMeses, " + "    MontoPorCuota, " + "    CantidadCuotas, " + "    CuotasPagadas, "
			+ "    EstadoAutorizacion, " + "    Estado " + "FROM " + "    Prestamos " + "WHERE ID_Cliente = ?";

	private static final String INSERTAR_PRESTAMO = "INSERT INTO Prestamos ("
			+ "    ID_Cliente, ID_Cuenta, FechaSolicitud, ImportePedido, ImporteAPagar, "
			+ "    PlazoMeses, MontoPorCuota, CantidadCuotas, CuotasPagadas, EstadoAutorizacion, Estado"
			+ ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";

	private static final String REPORTE_ESTADO_PRESTAMOS =
	        "SELECT EstadoAutorizacion, COUNT(*) AS Cantidad, SUM(ImportePedido) AS MontoTotal " +
	        "FROM Prestamos WHERE FechaSolicitud BETWEEN ? AND ? GROUP BY EstadoAutorizacion";

	@Override
	public List<Prestamo> readAll() {
		List<Prestamo> lista = new ArrayList<>();

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_TODOS);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				Prestamo prestamo = new Prestamo();

				prestamo.setId_prestamo(rs.getInt("ID_Prestamo"));
				prestamo.setId_cliente(rs.getInt("ID_Cliente"));
				prestamo.setId_cuenta(rs.getInt("ID_Cuenta"));
				prestamo.setFechaSolicitud(rs.getDate("FechaSolicitud"));
				prestamo.setImportePedido(rs.getBigDecimal("ImportePedido"));
				prestamo.setImporteAPagar(rs.getBigDecimal("ImporteAPagar"));
				prestamo.setPlazoMeses(rs.getInt("PlazoMeses"));
				prestamo.setMontoPorCuota(rs.getBigDecimal("MontoPorCuota"));
				prestamo.setCantidadCuotas(rs.getInt("CantidadCuotas"));
				prestamo.setEstadoAutorizacion(rs.getString("EstadoAutorizacion"));
				prestamo.setEstado(rs.getBoolean("Estado"));

				lista.add(prestamo);
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al leer la lista de préstamos.", e);
		}

		return lista;
	}

	@Override
	public List<Prestamo> obtenerPrestamoPorCliente(int idCliente) {
		List<Prestamo> lista = new ArrayList<>();

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(LEER_POR_CLIENTE)) {
			stmt.setInt(1, idCliente);

			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Prestamo prestamo = new Prestamo();

					asignarDatosPrestamo(rs, prestamo);

					prestamo.setCuotasPagadas(rs.getInt("CuotasPagadas"));

					lista.add(prestamo);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al buscar los préstamos por Cliente.", e);
		}

		return lista;
	}

	@Override
	public Prestamo obtenerPrestamoPorId(int idPrestamo) {
		Prestamo prestamo = null;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(BUSCAR_POR_ID)) {

			stmt.setInt(1, idPrestamo);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					prestamo = new Prestamo();
					asignarDatosPrestamo(rs, prestamo);
				}
			}
		} catch (SQLException e) {
			throw new DataAccessException("Error al buscar el préstamo por ID.", e);
		}

		return prestamo;
	}

	private void asignarDatosPrestamo(ResultSet rs, Prestamo prestamo) throws SQLException {
		prestamo.setId_prestamo(rs.getInt("ID_Prestamo"));
		prestamo.setId_cliente(rs.getInt("ID_Cliente"));
		prestamo.setId_cuenta(rs.getInt("ID_Cuenta"));
		prestamo.setFechaSolicitud(rs.getDate("FechaSolicitud"));
		prestamo.setImportePedido(rs.getBigDecimal("ImportePedido"));
		prestamo.setImporteAPagar(rs.getBigDecimal("ImporteAPagar"));
		prestamo.setPlazoMeses(rs.getInt("PlazoMeses"));
		prestamo.setMontoPorCuota(rs.getBigDecimal("MontoPorCuota"));
		prestamo.setCantidadCuotas(rs.getInt("CantidadCuotas"));
		prestamo.setEstadoAutorizacion(rs.getString("EstadoAutorizacion"));
		prestamo.setEstado(rs.getBoolean("Estado"));
	}

	@Override
	public boolean editarPrestamo(Prestamo prestamo) {
		int filasAfectadas = 0;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(ACTUALIZAR_PRESTAMO)) {

			stmt.setBigDecimal(1, prestamo.getImporteAPagar());
			stmt.setInt(2, prestamo.getPlazoMeses());
			stmt.setBigDecimal(3, prestamo.getMontoPorCuota());
			stmt.setString(4, prestamo.getEstadoAutorizacion());

			stmt.setInt(5, prestamo.getId_prestamo());

			filasAfectadas = stmt.executeUpdate();

		} catch (SQLException e) {
			throw new DataAccessException("Error al actualizar el préstamo.", e);
		}
		return filasAfectadas == 1;
	}

	@Override
	public boolean insertarPrestamo(Prestamo nuevoPrestamo) {
		int filasAfectadas = 0;

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				PreparedStatement stmt = conexion.prepareStatement(INSERTAR_PRESTAMO)) {
			stmt.setInt(1, nuevoPrestamo.getId_cliente());
			stmt.setInt(2, nuevoPrestamo.getId_cuenta());
			stmt.setDate(3, nuevoPrestamo.getFechaSolicitud());
			stmt.setBigDecimal(4, nuevoPrestamo.getImportePedido());
			stmt.setBigDecimal(5, nuevoPrestamo.getImporteAPagar());
			stmt.setInt(6, nuevoPrestamo.getPlazoMeses());
			stmt.setBigDecimal(7, nuevoPrestamo.getMontoPorCuota());
			stmt.setInt(8, nuevoPrestamo.getCantidadCuotas());
			stmt.setInt(9, nuevoPrestamo.getCuotasPagadas());
			stmt.setString(10, nuevoPrestamo.getEstadoAutorizacion());
			stmt.setBoolean(11, nuevoPrestamo.isEstado());

			filasAfectadas = stmt.executeUpdate();

		} catch (SQLException e) {
			throw new DataAccessException("Error al insertar la solicitud de préstamo.", e);
		}

		return filasAfectadas == 1;
	}

	@Override
	public boolean generarCuotasParaPrestamo(int idPrestamo) {
		String sql = "{CALL sp_GenerarCuotas(?)}";

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				CallableStatement stmt = conexion.prepareCall(sql)) {

			stmt.setInt(1, idPrestamo);
			stmt.execute();
			return true;
		} catch (SQLException e) {
			throw new DataAccessException("Error al generar las cuotas del préstamo.", e);
		}

	}

	@Override
	public boolean ejecutarSPCancelarPrestamo(int idPrestamo, int idCuentaDebito) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				CallableStatement stmt = conexion.prepareCall("{CALL sp_CancelarPrestamo(?, ?)}")) {

			stmt.setInt(1, idPrestamo);
			stmt.setInt(2, idCuentaDebito);

			stmt.execute();
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
			throw new DataAccessException(e.getMessage(), e);
		}
	}

	@Override

	public boolean rechazarPrestamo(int idPrestamo) {
		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				CallableStatement stmt = conexion.prepareCall("{CALL sp_rechazarPrestamo(?)}")) {

			stmt.setInt(1, idPrestamo);
			stmt.execute();
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
			throw new DataAccessException(e.getMessage(), e);
		}
	}

	@Override
	public boolean aprobarPrestamo(int idPrestamo) {

		try (Connection conexion = AdministradorDeConexiones.obtenerConexion();
				CallableStatement stmt = conexion.prepareCall("{CALL sp_aprobarPrestamo(?)}")) {

			stmt.setInt(1, idPrestamo);
			stmt.execute();
			return true;

		} catch (SQLException e) {
			e.printStackTrace();
			throw new DataAccessException(e.getMessage(), e);
		}
	}

	@Override
    public List<ReporteEstadoPrestamosDTO> generarReporteEstadoPrestamos(String fechaDesde, String fechaHasta) {
        List<ReporteEstadoPrestamosDTO> lista = new ArrayList<>();

        try (Connection con = AdministradorDeConexiones.obtenerConexion();
             PreparedStatement stmt = con.prepareStatement(REPORTE_ESTADO_PRESTAMOS)) {

            stmt.setString(1, fechaDesde + " 00:00:00");
            stmt.setString(2, fechaHasta + " 23:59:59");

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ReporteEstadoPrestamosDTO dto = new ReporteEstadoPrestamosDTO();
                    dto.setEstadoAutorizacion(rs.getString("EstadoAutorizacion"));
                    dto.setCantidad(rs.getInt("Cantidad"));
                    dto.setMontoTotal(rs.getBigDecimal("MontoTotal"));
                    lista.add(dto);
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al generar el reporte de estado de préstamos.", e);
        }

        return lista;
    }

}
