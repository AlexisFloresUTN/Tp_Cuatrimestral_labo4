package negocio;

import java.util.List;

import entidades.Movimiento;
import entidades.ReporteDTO;

public interface INegocioMovimiento {

	List<Movimiento> readAll();

	public List<Movimiento> leerMovPorIdCliente(int id);

	ReporteDTO generarReporteIngresosEgresos(String fechaDesde, String fechaHasta);

}
