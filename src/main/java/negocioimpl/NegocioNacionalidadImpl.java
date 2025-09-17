package negocioimpl;

import java.util.List;

import dao.INacionalidadDao;
import daoimpl.NacionalidadDaoImpl;
import entidades.Nacionalidad;

public class NegocioNacionalidadImpl {

	private INacionalidadDao NacionalidadDao;


	public NegocioNacionalidadImpl() {

		NacionalidadDao = new NacionalidadDaoImpl();
	}



	public List<Nacionalidad> readAllNac(){

		return NacionalidadDao.readAllNac();
	}

}
