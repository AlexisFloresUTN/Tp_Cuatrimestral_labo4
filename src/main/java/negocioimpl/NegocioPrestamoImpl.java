package negocioimpl;

import java.util.List;

import dao.IPrestamoDao;
import daoimpl.PrestamoDaoImpl;
import entidades.Prestamo;
import negocio.INegocioPrestamo;

public class NegocioPrestamoImpl implements INegocioPrestamo {

	private IPrestamoDao PrestamoDao;

	public NegocioPrestamoImpl() {

		PrestamoDao = new PrestamoDaoImpl();
	}

	public List<Prestamo> readAllLoc() {

		return PrestamoDao.readAll();
	}

	@Override
	public Prestamo obtenerPrestamoPorId(int idPrestamo) {
		return PrestamoDao.obtenerPrestamoPorId(idPrestamo);
	}

	@Override
	public List<Prestamo> obtenerPrestamoPorCliente(int idCliente) {
		return PrestamoDao.obtenerPrestamoPorCliente(idCliente);
	}

	@Override
	public boolean insertarPrestamo(Prestamo nuevoPrestamo) {
		return PrestamoDao.insertarPrestamo(nuevoPrestamo);
	}

	@Override
	public boolean generarCuotasParaPrestamo(int idPrestamo) {
		return PrestamoDao.generarCuotasParaPrestamo(idPrestamo);

	}

	@Override
	public boolean cancelarPrestamoCompleto(int idPrestamo, int idCuentaDebito) {
		IPrestamoDao prestamoDao = new PrestamoDaoImpl();
		return prestamoDao.ejecutarSPCancelarPrestamo(idPrestamo, idCuentaDebito);
	}

	@Override
	public boolean rechazarPrestamo(int idPrestamo) {
		return PrestamoDao.rechazarPrestamo(idPrestamo);
	}

	@Override
	public boolean aprobarPrestamo(int idPrestamo) {
		return PrestamoDao.aprobarPrestamo(idPrestamo);
	}

}
