package negocio;

import java.util.List;

import entidades.Prestamo;

public interface INegocioPrestamo {

	public List<Prestamo> obtenerPrestamoPorCliente(int idCliente);
	boolean insertarPrestamo(Prestamo nuevoPrestamo);
	public boolean generarCuotasParaPrestamo(int idPrestamo);
	public Prestamo obtenerPrestamoPorId(int idPrestamo);
	public boolean cancelarPrestamoCompleto(int idPrestamo, int idCuentaDebito);
	public boolean rechazarPrestamo(int idPrestamo);
	boolean aprobarPrestamo(int idPrestamo);

}
