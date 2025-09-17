package dao;

import java.util.List;

import entidades.Provincia;

public interface IProvinciaDao {

	public List<Provincia> readAllProv();

	public Provincia obtenerProvinciaPorId(int id);

}
