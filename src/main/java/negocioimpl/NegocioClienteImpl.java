package negocioimpl;

import java.util.List;

import dao.IClienteDao;
import daoimpl.ClienteDaoImpl;
import entidades.Cliente;
import entidades.ReporteClientesActivosDTO;
import entidades.Usuario;
import excepciones.DataAccessException;
import negocio.INegocioCliente;

public class NegocioClienteImpl implements INegocioCliente {

	private IClienteDao clienteDao;

	public NegocioClienteImpl() {
		this.clienteDao = new ClienteDaoImpl();
	}

	@Override
	public List<Cliente> readAll() {
		return clienteDao.readAll();
	}

	@Override
	public boolean CrearCliente(Cliente cliente) {
		return clienteDao.insert(cliente);
	}

	@Override
	public Cliente obtenerClientePorIdCuenta(int idCuenta) {
		return null;
	}

	@Override
	public void editarCliente(Cliente cliente) {
		clienteDao.update(cliente);
	}

	@Override
	public Cliente obtenerClientePorId(int id) throws DataAccessException {
		return clienteDao.obtenerClientePorId(id);
	}

	@Override
	public boolean actualizarCliente(Cliente cliente) {

		return clienteDao.update(cliente);
	}

	@Override
	public boolean crearClienteYUsuario(Cliente cliente, Usuario usuario) {
		return clienteDao.insertarClienteYUsuario(cliente, usuario);

	}

	@Override
	public boolean bajalogica(int Id) {
		// TODO Auto-generated method stub
		return clienteDao.bajaLogica(Id);
	}

	@Override
	public boolean altalogica(int Id) {
		// TODO Auto-generated method stub
		return clienteDao.altaLogica(Id);
	}

	@Override
	public Cliente obtenerClientePorUsuario(Usuario usr) {

		return clienteDao.obtenerClientePorIdUsuario(usr.getId());
	}

	@Override
	public Cliente buscarPorDniYCorreo(String dni, String correo) {

		return clienteDao.buscarPorDniYCorreo(dni, correo);
	}

	@Override
	public boolean actualizarDatosContacto(Cliente cliente) {
		return clienteDao.actualizarDatosContacto(cliente);

	}

	@Override
	public List<ReporteClientesActivosDTO> generarReporteClientesActivos() {
		return clienteDao.generarReporteClientesActivos();
	}

}
