package negocio;

import java.util.List;

import entidades.Cliente;
import entidades.ReporteClientesActivosDTO;
import entidades.Usuario;

public interface INegocioCliente {


	public List<Cliente>readAll();

	boolean CrearCliente(Cliente cliente);

	public Cliente obtenerClientePorId(int id);

	public Cliente obtenerClientePorIdCuenta(int idCuenta);

	public void editarCliente(Cliente cliente);

	boolean crearClienteYUsuario(Cliente cliente, Usuario usuario);

	public boolean actualizarCliente(Cliente cliente);

	public boolean bajalogica(int Id);

	public boolean altalogica(int idCliente);

	public Cliente obtenerClientePorUsuario( Usuario usr);

	public boolean actualizarDatosContacto(Cliente cliente);

	public Cliente buscarPorDniYCorreo(String dni, String correo);

	List<ReporteClientesActivosDTO> generarReporteClientesActivos();



}
