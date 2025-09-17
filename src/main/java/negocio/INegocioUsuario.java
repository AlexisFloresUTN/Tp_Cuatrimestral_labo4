package negocio;

import entidades.Usuario;

public interface INegocioUsuario {

	public boolean CrearUsuario(Usuario usuario);
	public Usuario obtenerUsuarioPorCredenciales(String nombre, String pass);
	int insertarYDevolverId(Usuario usuario);
	boolean verificarContrasena(int id, String passActual);
	boolean actualizarContrasena(int id, String passNueva);
	Usuario obtenerUsuarioPorId(int id);

}
