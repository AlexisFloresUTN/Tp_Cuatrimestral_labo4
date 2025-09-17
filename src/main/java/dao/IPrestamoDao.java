package dao;

import java.util.List;

import entidades.Prestamo;
import entidades.ReporteEstadoPrestamosDTO;

public interface IPrestamoDao {

	List<Prestamo> readAll();
	public Prestamo obtenerPrestamoPorId(int idPrestamo);
	boolean editarPrestamo(Prestamo prestamo);
	public List<Prestamo> obtenerPrestamoPorCliente(int idCliente);
	boolean insertarPrestamo(Prestamo nuevoPrestamo);
	public boolean generarCuotasParaPrestamo(int idPrestamo);
	public boolean ejecutarSPCancelarPrestamo(int idPrestamo, int idCuentaDebito);
	boolean rechazarPrestamo(int idPrestamo);
	boolean aprobarPrestamo(int idPrestamo);
    List<ReporteEstadoPrestamosDTO> generarReporteEstadoPrestamos(String fechaDesde, String fechaHasta);


}
