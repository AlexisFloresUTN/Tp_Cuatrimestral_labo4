package dao;

import entidades.Usuario;

public interface IUsuarioDao {

		public boolean insert(Usuario usuario);
	    boolean existe(String nombreUsuario, String pass);
	    public boolean update(Usuario usuario_a_modificar);
	    public Usuario obtenerUsuarioPorNombre(String nombreUsuario);
		public String obtenerTipoUsuario(String nombreUsuario);
		public int obtenerIdUsuario(String nombreUsuario);
		public Usuario obtenerUsuarioPorId(int id);
		public Usuario obtenerUsuarioPorCredenciales(String nombre, String pass);
		public int insertarYDevolverId(Usuario usuario);
		Usuario obtenerUsuarioPorIdCliente(int id);
		public boolean verificarContrasena(int id, String passActual);
		public boolean actualizarContrasena(int id, String passNueva);
}
