package servlets;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.IGeneroDao;
import dao.ILocalidadDao;
import dao.IMovimientoDao;
import dao.INacionalidadDao;
import dao.IProvinciaDao;
import daoimpl.GeneroDaoImpl;
import daoimpl.LocalidadDaoImpl;
import daoimpl.MovimientoDaoImpl;
import daoimpl.NacionalidadDaoImpl;
import daoimpl.ProvinciaDaoImpl;
import entidades.Cliente;
import entidades.Genero;
import entidades.Localidad;
import entidades.Movimiento;
import entidades.Nacionalidad;
import entidades.Provincia;
import entidades.ReporteClientesActivosDTO;
import entidades.TipoUsuario;
import entidades.Usuario;
import negocio.INegocioCliente;
import negocioimpl.NegocioClienteImpl;
import util.IServletAccion;
import util.Redireccionador;

/**
 * Servlet implementation class GestorClienteServlet
 */
@WebServlet("/GestorClienteServlet")
public class GestorClienteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private INegocioCliente negCliente;
	private IProvinciaDao provinciaDao;
	private INacionalidadDao nacionalidadDao;
	private ILocalidadDao localidadDao;
	private IGeneroDao generoDao;
	private Map<String, IServletAccion> acciones = new HashMap<>();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public GestorClienteServlet() {
		super();
		negCliente = new NegocioClienteImpl();
		provinciaDao = new ProvinciaDaoImpl();
		localidadDao = new LocalidadDaoImpl();
		nacionalidadDao = new NacionalidadDaoImpl();
		generoDao = new GeneroDaoImpl();
	}

	@Override
	public void init() throws ServletException {

		acciones.put("detalleCliente", this::detalleCliente);
		acciones.put("editarCliente", this::editarCliente);
		acciones.put("listarClientes", this::listarClientes);
		acciones.put("nuevoCliente", this::nuevoCliente);
		acciones.put("guardarNuevoCliente", this::guardarNuevoCliente);
		acciones.put("actualizarCliente", this::actualizarCliente);
		acciones.put("bajaLogica", this::bajaLogica);
		acciones.put("altaLogica", this::altaLogica);
		acciones.put("listarMovimientosPorCliente", this::listarMovimientosPorCliente);
		acciones.put("generarReporteClientesActivos", this::generarReporteClientesActivos);

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		if (!validarSesion(request, response)) {
			return;
		}
		manejarAccion(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String accion = request.getParameter("accion");

		if (accion != null && accion.equals("altaCliente")) {
			altaLogica(request, response);
		}

		if (accion != null && accion.equals("actualizarCliente")) {
			actualizarCliente(request, response);
		}
		if (accion != null && accion.equals("guardarNuevoCliente")) {
			guardarNuevoCliente(request, response);
		}

		if (accion != null && accion.equals("bajaCliente")) {
			bajaLogica(request, response);
		}

		if (accion != null && accion.equals("generarReporteClientesActivos")) {
			generarReporteClientesActivos(request, response);
		}

		if (!validarSesion(request, response)) {
			return;
		}
	}

	private void manejarAccion(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String accion = request.getParameter("accion");

		if (accion == null || !acciones.containsKey(accion)) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no especificada o no válida.");
			return;
		}

		acciones.get(accion).execute(request, response);
	}

	private void detalleCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int idCliente = Integer.parseInt(request.getParameter("id").toString());

		request.setAttribute("cliente", negCliente.obtenerClientePorId(idCliente));

		Redireccionador.irA(request, response, "detalleCliente.jsp");
	}

	private void editarCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int idCliente = Integer.parseInt(request.getParameter("id"));

		request.setAttribute("cliente", negCliente.obtenerClientePorId(idCliente));
		request.setAttribute("listaProvincias", provinciaDao.readAllProv());
		request.setAttribute("listaNacionalidades", nacionalidadDao.readAllNac());
		request.setAttribute("listaLocalidades", localidadDao.readAllLoc());
		request.setAttribute("listaGeneros", generoDao.readAll());

		Redireccionador.irA(request, response, "editarCliente.jsp");

	}

	private void listarClientes(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setAttribute("listaClientes", negCliente.readAll());
		Redireccionador.irA(request, response, "listarClientes.jsp");

	}

	private void nuevoCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, NumberFormatException {

		request.setAttribute("listaProvincias", provinciaDao.readAllProv());
		request.setAttribute("listaNacionalidades", nacionalidadDao.readAllNac());
		request.setAttribute("listaLocalidades", localidadDao.readAllLoc());
		request.setAttribute("listaGeneros", generoDao.readAll());

		Redireccionador.irA(request, response, "nuevoCliente.jsp");

	}

	private void guardarNuevoCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, NumberFormatException {
		HttpSession session = request.getSession(false);
		Usuario usuario = (Usuario) session.getAttribute("usuario");
		String adminPassword = request.getParameter("adminPassword");
		if (usuario != null && usuario.getContraseña().equals(adminPassword)) {
			Cliente nuevoCliente = construirClienteDesdeRequest(request);
			Usuario nuevoUsuario = construirUsuarioDesdeCliente(nuevoCliente);

			INegocioCliente negocioCliente = new NegocioClienteImpl();
			boolean exito = negocioCliente.crearClienteYUsuario(nuevoCliente, nuevoUsuario);

			if (exito) {
				listarClientes(request, response);

			} else {
				response.sendRedirect("error.jsp?msg=fallo_insert");
			}
			return;
		} else {
			request.setAttribute("mensajeError", "Contraseña de administrador incorrecta. La operación fue cancelada.");
			nuevoCliente(request, response);
		}
	}

	private boolean validarSesion(HttpServletRequest request, HttpServletResponse response) throws IOException {
		HttpSession session = request.getSession(false);
		Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuario") : null;

		if (usuario == null) {
			response.sendRedirect(request.getContextPath() + "/login.jsp");
			return false;
		}
		return true;
	}

	private void actualizarCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {

			Cliente clienteAActualizar = construirClienteDesdeRequest(request);

			boolean exito = negCliente.actualizarCliente(clienteAActualizar);

			if (exito) {

				Cliente clienteActualizado = negCliente.obtenerClientePorId(clienteAActualizar.getId());
				request.setAttribute("cliente", clienteActualizado);
				request.setAttribute("alerta", "Cliente actualizado correctamente.");
				request.setAttribute("listaProvincias", provinciaDao.readAllProv());
				request.setAttribute("listaNacionalidades", nacionalidadDao.readAllNac());
				request.setAttribute("listaLocalidades", localidadDao.readAllLoc());
				request.setAttribute("listaGeneros", generoDao.readAll());
				Redireccionador.irA(request, response, "editarCliente.jsp");
			} else {
				request.getRequestDispatcher("error.jsp");
			}

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Ocurrió un error inesperado al actualizar: " + e.getMessage());
			request.setAttribute("cliente",
					negCliente.obtenerClientePorId(Integer.parseInt(request.getParameter("id"))));
			editarCliente(request, response);

		}
	}

	private void bajaLogica(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int idCliente = Integer.parseInt(request.getParameter("id"));
		negCliente.bajalogica(idCliente);
		request.setAttribute("listaClientes", negCliente.readAll());
		Redireccionador.irA(request, response, "listarClientes.jsp");
	}

	private void altaLogica(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int idCliente = Integer.parseInt(request.getParameter("id"));
		negCliente.altalogica(idCliente);
		request.setAttribute("listaClientes", negCliente.readAll());
		Redireccionador.irA(request, response, "listarClientes.jsp");

	}

	private Cliente construirClienteDesdeRequest(HttpServletRequest request) {

		String idClienteStr = request.getParameter("id");
		int idCliente = (idClienteStr != null && !idClienteStr.isEmpty()) ? Integer.parseInt(idClienteStr) : 0;

		String dni = request.getParameter("dni");
		String cuil = request.getParameter("cuil");

		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");
		String fechaNacStr = request.getParameter("fechaNacimiento");
		String mail = request.getParameter("mail");
		String telefono = request.getParameter("telefono");

		int idGenero = Integer.parseInt(request.getParameter("genero"));
		int idNacionalidad = Integer.parseInt(request.getParameter("nacionalidad"));
		int idProvincia = Integer.parseInt(request.getParameter("provincia"));
		int idLocalidad = Integer.parseInt(request.getParameter("localidad"));

		Genero genero = new Genero();
		genero.setId(idGenero);

		Nacionalidad nacionalidad = new Nacionalidad();
		nacionalidad.setId(idNacionalidad);

		Provincia provincia = new Provincia();
		provincia.setId(idProvincia);

		Localidad localidad = new Localidad();
		localidad.setId(idLocalidad);

		Cliente cliente = new Cliente();

		cliente.setId(idCliente);
		cliente.setDni(dni);
		cliente.setCuil(cuil);
		cliente.setNombre(nombre);
		cliente.setApellido(apellido);
		cliente.setFechaNacimiento(java.sql.Date.valueOf(fechaNacStr));
		cliente.setMail(mail);
		cliente.setTelefono(telefono);
		cliente.setGenero(genero);
		cliente.setNacionalidad(nacionalidad);
		cliente.setProvincia(provincia);
		cliente.setLocalidad(localidad);

		return cliente;
	}

	private Usuario construirUsuarioDesdeCliente(Cliente cliente) {
		Usuario usuario = new Usuario();

		usuario.setId(0);
		//
		usuario.setNombreUsuario(cliente.getDni());
		usuario.setContraseña(cliente.getDni());
		usuario.setTipoUsuario(new TipoUsuario(1));
		usuario.setEstado(true);
		return usuario;
	}

	private void listarMovimientosPorCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Cliente cliente = negCliente.obtenerClientePorUsuario((Usuario) request.getSession().getAttribute("usuario"));
		IMovimientoDao daoMovimiento = new MovimientoDaoImpl();
		List<Movimiento> listaMovimiento = daoMovimiento.buscarMovPorIdCliente(cliente.getId());

		request.setAttribute("listaMovimientos", listaMovimiento);

		Redireccionador.irC(request, response, "/cliente/verMovimientos.jsp");
	}

	protected void generarReporteClientesActivos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			List<ReporteClientesActivosDTO> resultado = negCliente.generarReporteClientesActivos();

			request.setAttribute("reporteGenerado", true);
			request.setAttribute("tituloReporte", "Clientes Activos vs. Inactivos");
			request.setAttribute("listaResultados", resultado);
			request.setAttribute("rutaResultadoJSP", "_resultadoClientesActivos.jsp");

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("mensajeError", "No se pudo generar el reporte de clientes.");
		}

		Redireccionador.irA(request, response, "Reportes.jsp");
	}

}
