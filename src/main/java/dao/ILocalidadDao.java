package dao;

import java.util.List;

import entidades.Localidad;

public interface ILocalidadDao {

	public List<Localidad> readAllLoc();

	public Localidad obtenerLocalidadPorId(int id);

}
