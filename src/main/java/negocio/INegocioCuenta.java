package negocio;

import java.util.List;

import entidades.Cuenta;

public interface INegocioCuenta {

	public List<Cuenta> readAll();


	void CrearCuenta(Cuenta cuenta);


	public Cuenta obtenerCuentaPorId(int idCuenta);


	public void update(Cuenta cuenta);


	//void desactivarCuenta(int idCuenta);


	boolean darBajaCuenta(int idCuenta);


	public boolean activarCuenta(int idCuenta);


	public Cuenta obtenerCuentaPorCbu(String cbu);


	List<Cuenta> CuentasPorCliente(int id);



}
