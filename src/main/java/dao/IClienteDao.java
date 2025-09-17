package dao;

import java.util.List;

import entidades.Cliente;
import entidades.ReporteClientesActivosDTO;
import entidades.Usuario;

public interface IClienteDao {

	public List<Cliente> readAll();

	public Cliente obtenerClientePorId(int id);

	public Cliente obtenerClientePorIdUsuario(int id);

	boolean insert(Cliente cliente);

	public Cliente obtenerClientePorIdCuenta(int idCuenta);

	boolean update(Cliente cliente);

	public boolean insertarClienteYUsuario(Cliente nuevoCliente, Usuario nuevoUsuario);

	boolean altaLogica(int idCliente);

	boolean bajaLogica(int idCliente);

	Cliente buscarPorDniYCorreo(String dni, String correo);

	public boolean actualizarDatosContacto(Cliente cliente);

	List<ReporteClientesActivosDTO> generarReporteClientesActivos();

}
