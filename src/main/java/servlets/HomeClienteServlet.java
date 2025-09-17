package servlets;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidades.Cliente;
import entidades.Cuenta;
import entidades.Usuario;
import negocio.INegocioCliente;
import negocio.INegocioCuenta;
import negocio.INegocioMovimiento;
import negocio.INegocioUsuario;
import negocioimpl.NegocioClienteImpl;
import negocioimpl.NegocioCuentaImpl;
import negocioimpl.NegocioMovimientoImpl;
import negocioimpl.NegocioUsuarioImpl;
import util.IServletAccion;
import util.MailSender;
import util.Redireccionador;

/**
 * Servlet implementation class HomeClienteServlet
 */
@WebServlet("/HomeClienteServlet")
public class HomeClienteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private Map<String, IServletAccion> accionesGet = new HashMap<>();
	private Map<String, IServletAccion> accionesPost = new HashMap<>();

	private INegocioCuenta negCuenta;
	private INegocioCliente negCliente;
	private INegocioMovimiento negMovimiento;
	private INegocioUsuario negUsuario;

	public HomeClienteServlet() {
		super();
		negMovimiento = new NegocioMovimientoImpl();
		negCuenta = new NegocioCuentaImpl();
		negCliente = new NegocioClienteImpl();
		negUsuario = new NegocioUsuarioImpl();
	}

	@Override
	public void init() throws ServletException {

		// Acciones GET
		accionesGet.put("inicio", this::inicio);
		accionesGet.put("verPerfil", this::mostrarFormularioPerfilCliente);

		// Acciones POST
		accionesPost.put("recuperarContrasenia", this::recuperarContrasenia);
		accionesPost.put("actualizarPerfil", this::actualizarPerfil);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		manejarAccion(request, response, accionesGet);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		manejarAccion(request, response, accionesPost);
	}

	private void manejarAccion(HttpServletRequest request, HttpServletResponse response,
			Map<String, IServletAccion> mapaAcciones) throws ServletException, IOException {

		String accion = request.getParameter("accion");

		if (accion == null || !mapaAcciones.containsKey(accion)) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no especificada o no válida.");
			return;
		}

		mapaAcciones.get(accion).execute(request, response);
	}

	private void inicio(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");

		if (usuario == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		Cliente cliente = negCliente.obtenerClientePorUsuario(usuario);
		List<Cuenta> cuentas = negCuenta.CuentasPorCliente(cliente.getId());

		request.setAttribute("movimientos", negMovimiento.leerMovPorIdCliente(cliente.getId()));
		request.setAttribute("listaCuentas", cuentas);

		Redireccionador.irC(request, response, "inicio.jsp");
	}

	private void mostrarFormularioPerfilCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Usuario usuario = (Usuario) request.getSession().getAttribute("usuario");

		if (usuario == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		Cliente cliente = negCliente.obtenerClientePorUsuario(usuario);
		request.setAttribute("cliente", cliente);

		Redireccionador.irC(request, response, "perfilCliente.jsp");

	}

	private void actualizarPerfil(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Usuario usuarioActual = (Usuario) request.getSession().getAttribute("usuario");

		String passActual = request.getParameter("passActual");
		String passNueva = request.getParameter("passNueva");

		boolean cambioDePassExitoso = true;
		boolean actualizacionDatosContacto = false;

		if (passActual != null && !passActual.isEmpty() && passNueva != null && !passNueva.isEmpty()) {

			boolean esPassCorrecta = negUsuario.verificarContrasena(usuarioActual.getId(), passActual);

			if (esPassCorrecta) {
				cambioDePassExitoso = negUsuario.actualizarContrasena(usuarioActual.getId(), passNueva);
				if (!cambioDePassExitoso) {
					request.setAttribute("mensajeError", "No se pudo actualizar la contraseña.");
				}
			} else {
				request.setAttribute("mensajeError", "La contraseña actual es incorrecta.");
				cambioDePassExitoso = false;
			}
		}

		String email = request.getParameter("mail");
		String telefono = request.getParameter("telefono");

		if ((email != null && !email.isEmpty()) || (telefono != null && !telefono.isEmpty())) {

			Cliente cliente = negCliente.obtenerClientePorUsuario(usuarioActual);

			if (cliente != null) {
				cliente.setMail(email);
				cliente.setTelefono(telefono);

				actualizacionDatosContacto = negCliente.actualizarDatosContacto(cliente);

				if (!actualizacionDatosContacto) {
					request.setAttribute("mensajeError", "No se pudieron actualizar los datos de contacto.");
				}
			}
		}

		if (cambioDePassExitoso || actualizacionDatosContacto) {
			request.setAttribute("mensajeExito", "¡Tu perfil ha sido actualizado exitosamente!");
		}

		mostrarFormularioPerfilCliente(request, response);
	}

	private void recuperarContrasenia(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String dni = request.getParameter("dni");
		String correo = request.getParameter("correo");

		INegocioCliente clienteDao = new NegocioClienteImpl();
		Cliente cliente = clienteDao.buscarPorDniYCorreo(dni, correo);

		if (cliente != null) {
			INegocioUsuario usuarioDao = new NegocioUsuarioImpl();
			Usuario usuario = usuarioDao.obtenerUsuarioPorId(cliente.getId());

			if (usuario != null) {
				boolean enviado = MailSender.enviarContrasenia(cliente.getMail(), usuario.getNombreUsuario(),
						usuario.getContraseña());

				if (enviado) {
					request.setAttribute("mensajeExito", "Se ha enviado un correo con tus credenciales.");
				} else {
					request.setAttribute("mensajeError", "No se pudo enviar el correo. Inténtalo más tarde.");
				}
			} else {
				request.setAttribute("mensajeError", "No se encontraron datos de usuario para este cliente.");
			}
		} else {
			request.setAttribute("mensajeError",
					"Los datos ingresados (DNI y correo) no coinciden con ningún cliente registrado.");
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher("login.jsp");
		dispatcher.forward(request, response);
	}
}
