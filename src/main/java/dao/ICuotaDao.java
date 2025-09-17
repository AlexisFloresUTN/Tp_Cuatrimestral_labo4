package dao;

import java.util.List;

import entidades.Cuotas;

public interface ICuotaDao {

	boolean existenCuotasParaPrestamo(int idPrestamo);
	Cuotas obtenerProximaCuotaPendiente(int idPrestamo);
	List<Cuotas> obtenerCuotasPendientes(int idPrestamo);
	boolean ejecutarSPPagarCuota(int idCuota, int idCuentaDebito);
	List<Cuotas> obtenerCuotasPorId(int idPrestamo);
}
