package negocioimpl;

import java.util.List;

import dao.ICuentaDao;
import daoimpl.CuentaDaoImpl;
import entidades.Cuenta;
import excepciones.DataAccessException;
import negocio.INegocioCuenta;

public class NegocioCuentaImpl implements INegocioCuenta {

	private ICuentaDao cuentaDao;

	public NegocioCuentaImpl() {

		cuentaDao = new CuentaDaoImpl();
	}

	@Override
	public List<Cuenta> readAll() {

		return cuentaDao.readAll();
	}

	@Override
	public void CrearCuenta(Cuenta cuenta) {

		String numeroCuenta = "CTA-" + System.currentTimeMillis();
		cuenta.setNumeroCuenta(numeroCuenta);

		String cbu = "017" + String.format("%019d", new java.util.Random().nextLong(1000000000000000000L));
		cuenta.setCBU(cbu.substring(0, 22));

		try {
			boolean seGuardo = cuentaDao.insert(cuenta);
			if (!seGuardo) {
				throw new DataAccessException("La inserción en la base de datos no afectó ninguna fila.", null);
			}
		} catch (DataAccessException e) {
			throw e;
		}
	}



	@Override
	public Cuenta obtenerCuentaPorId(int idCuenta) {
		return cuentaDao.obtenerCuentaPorId(idCuenta);
	}

	public void actualizarCuenta(Cuenta cuenta) {
        boolean actualizado = cuentaDao.update(cuenta);
        if (!actualizado) {
            throw new DataAccessException("No se pudo actualizar la cuenta.", null);
        }
    }

	@Override
	public void update(Cuenta cuenta) {
		cuentaDao.update(cuenta);
	}

	@Override

	public boolean darBajaCuenta(int idCuenta) {

	 return	cuentaDao.darBajaCuenta(idCuenta);
	}

	 @Override

	 public boolean activarCuenta(int idCuenta) {

		 return cuentaDao.activarCuenta(idCuenta);
	 }

	@Override
	public List<Cuenta> CuentasPorCliente(int id) {
		return cuentaDao.CuentasPorCliente(id);

	}

	@Override
	public Cuenta obtenerCuentaPorCbu(String cbuDestino) {

		return	cuentaDao.obtenerCuentaPorCbu(cbuDestino);
	}

}
