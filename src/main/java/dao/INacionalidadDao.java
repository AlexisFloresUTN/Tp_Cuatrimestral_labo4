package dao;

import java.util.List;

import entidades.Nacionalidad;

public interface INacionalidadDao {

	public List<Nacionalidad> readAllNac();

	public Nacionalidad obtenerNacionalidadPorId(int id);
}
