package negocio;

import java.math.BigDecimal;
import java.util.List;

import entidades.Cuotas;

public interface INegocioCuota {

	public Cuotas obetenerProximaCuota(int idPrestamo);
	public BigDecimal obtenerDeudaTotal(int idPrestamo);
	public boolean pagarCuota(int idCuota, int idCuentaDebito);
	public List<Cuotas> obtenerCuotasPorIdPrestamo(int idPrestamo);
	public boolean existenCuotasParaPrestamo(int idPrestamo);

}
