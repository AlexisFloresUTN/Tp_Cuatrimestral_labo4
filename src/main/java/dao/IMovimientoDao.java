package dao;

import java.util.List;

import entidades.Movimiento;
import entidades.ReporteDTO;
import entidades.TipoMovimiento;

public interface IMovimientoDao {

	List<Movimiento> readAll();

	Object leerMovPorCuenta(int idCuenta);

	List<TipoMovimiento> readAllTMov();

	Movimiento buscarMovPorId(int idMov);

	boolean editarMovimiento(Movimiento movimientoAEditar);

	List<Movimiento> buscarMovPorIdCliente(int id);

	ReporteDTO generarReporteIngresosEgresos(String fechaDesde, String fechaHasta);

	}

