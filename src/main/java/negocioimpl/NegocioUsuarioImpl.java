package negocioimpl;

import dao.IUsuarioDao;
import daoimpl.UsuarioDaoImpl;
import entidades.Usuario;
import negocio.INegocioUsuario;

public class NegocioUsuarioImpl implements INegocioUsuario {

	private IUsuarioDao UsuarioDao;

	public NegocioUsuarioImpl() {

		UsuarioDao = new UsuarioDaoImpl();
	}

	@Override
	public boolean CrearUsuario(Usuario usuario) {
		return UsuarioDao.insert(usuario);
	}

	@Override

	public Usuario obtenerUsuarioPorCredenciales(String nombre, String pass) {

		return UsuarioDao.obtenerUsuarioPorCredenciales(nombre, pass);
	}

	@Override

	public int insertarYDevolverId(Usuario usuario) {
		return UsuarioDao.insertarYDevolverId(usuario);
	}

	@Override
	public boolean verificarContrasena(int id, String passActual) {
		return UsuarioDao.verificarContrasena(id, passActual);
	}

	@Override
	public Usuario obtenerUsuarioPorId(int id) {
		return UsuarioDao.obtenerUsuarioPorId(id);
	}

	@Override
	public boolean actualizarContrasena(int id, String passNueva) {
		return UsuarioDao.actualizarContrasena(id, passNueva);

	}

}
