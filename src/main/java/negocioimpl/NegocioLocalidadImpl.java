package negocioimpl;

import java.util.List;

import dao.ILocalidadDao;
import daoimpl.LocalidadDaoImpl;
import entidades.Localidad;

public class NegocioLocalidadImpl {
	private ILocalidadDao LocalidadDao;


	public NegocioLocalidadImpl() {

		LocalidadDao = new LocalidadDaoImpl();
	}



	public List<Localidad> readAllLoc(){

		return LocalidadDao.readAllLoc();
	}

}

