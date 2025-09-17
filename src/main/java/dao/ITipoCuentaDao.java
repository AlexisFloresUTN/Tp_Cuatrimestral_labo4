package dao;

import java.util.List;

import entidades.TipoCuenta;

public interface ITipoCuentaDao {

	public TipoCuenta ObtenerTipoCuentaPorId(int id);

	List<TipoCuenta> readAll();

}
