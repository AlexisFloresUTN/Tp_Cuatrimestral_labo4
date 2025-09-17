package negocioimpl;

import java.math.BigDecimal;
import java.util.List;

import dao.ICuotaDao;
import daoimpl.CuotaDaoImpl;
import entidades.Cuotas;
import negocio.INegocioCuota;

public class NegocioCuotaImpl implements INegocioCuota {

	private ICuotaDao CuotaDao;

	public NegocioCuotaImpl() {

		CuotaDao = new CuotaDaoImpl();
	}

	@Override
	public Cuotas obetenerProximaCuota(int idPrestamo) {

		return CuotaDao.obtenerProximaCuotaPendiente(idPrestamo);
	}

	@Override
	public BigDecimal obtenerDeudaTotal(int idPrestamo) {

		List<Cuotas> cuotasPendientes = CuotaDao.obtenerCuotasPendientes(idPrestamo);

		BigDecimal saldoTotal = BigDecimal.ZERO;

		for (Cuotas cuota : cuotasPendientes) {
			saldoTotal = saldoTotal.add(cuota.getMontoCuota());
		}

		return saldoTotal;
	}

	@Override
	public boolean pagarCuota(int idCuota, int idCuentaDebito) {
		ICuotaDao cuotaDao = new CuotaDaoImpl();
		return cuotaDao.ejecutarSPPagarCuota(idCuota, idCuentaDebito);
	}

	@Override
	public List<Cuotas> obtenerCuotasPorIdPrestamo(int idPrestamo) {
		return CuotaDao.obtenerCuotasPorId(idPrestamo);
	}

	@Override
	public boolean existenCuotasParaPrestamo(int idPrestamo) {
		return CuotaDao.existenCuotasParaPrestamo(idPrestamo) ;
	}

}
