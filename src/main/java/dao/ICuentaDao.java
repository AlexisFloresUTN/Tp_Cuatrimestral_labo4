package dao;

import java.util.List;

import entidades.Cuenta;

public interface ICuentaDao {

	public List<Cuenta> readAll();

	boolean insert(Cuenta cuenta);

	public Cuenta obtenerCuentaPorId(int id);

	boolean update(Cuenta cuenta);

	public boolean darBajaCuenta(int idCuenta);

	public boolean activarCuenta(int idCuenta);

	public List<Cuenta> CuentasPorCliente(int idCliente);

	public Cuenta obtenerCuentaPorCbu(String cbu);
}
