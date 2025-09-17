package negocioimpl;

import java.util.List;

import dao.IMovimientoDao;
import daoimpl.MovimientoDaoImpl;
import entidades.Movimiento;
import entidades.ReporteDTO;
import entidades.TipoMovimiento;
import negocio.INegocioMovimiento;

public class NegocioMovimientoImpl implements INegocioMovimiento{
	private IMovimientoDao MovimientoDao;

	public NegocioMovimientoImpl() {

		MovimientoDao = new MovimientoDaoImpl();
	}

	@Override
	public List<Movimiento> readAll() {

		return MovimientoDao.readAll();
	}

	public List<TipoMovimiento> readAllTMov() {

		return MovimientoDao.readAllTMov();
	}

	@Override
	public List<Movimiento> leerMovPorIdCliente(int id) {
		return MovimientoDao.buscarMovPorIdCliente(id);
	}

	@Override
	public ReporteDTO generarReporteIngresosEgresos(String fechaDesde, String fechaHasta) {
		return MovimientoDao.generarReporteIngresosEgresos(fechaDesde, fechaHasta);

	}
}
