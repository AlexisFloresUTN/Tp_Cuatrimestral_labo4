package negocioimpl;

import java.util.List;

import dao.IProvinciaDao;
import daoimpl.ProvinciaDaoImpl;
import entidades.Provincia;

public class NegocioProvinciaImpl {

	private IProvinciaDao ProvinciaDao;


	public NegocioProvinciaImpl() {

		ProvinciaDao = new ProvinciaDaoImpl();
	}



	public List<Provincia> readAllProv(){

		return ProvinciaDao.readAllProv();
	}

}
