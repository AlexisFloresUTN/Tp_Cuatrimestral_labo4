package dao;

import java.util.List;

import entidades.Transferencia;

public interface ITransferenciaDao {

	public List<Transferencia> readAll();

	public boolean insert(Transferencia transferencia);

}
