package dao;

import java.util.List;

import entidades.Genero;

public interface IGeneroDao {

	public Genero obtenerGeneroPorId(int id);

	public List<Genero> readAll();

}
