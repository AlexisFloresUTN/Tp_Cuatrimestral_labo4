package servlets;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.IClienteDao;
import dao.ICuotaDao;
import dao.IMovimientoDao;
import dao.IPrestamoDao;
import daoimpl.ClienteDaoImpl;
import daoimpl.CuotaDaoImpl;
import daoimpl.MovimientoDaoImpl;
import daoimpl.PrestamoDaoImpl;
import entidades.Cliente;
import entidades.Cuenta;
import entidades.Cuotas;
import entidades.Movimiento;
import entidades.Prestamo;
import entidades.TipoCuenta;
import entidades.TipoMovimiento;
import entidades.Usuario;
import excepciones.DataAccessException;
import negocio.INegocioCliente;
import negocio.INegocioCuenta;
import negocio.INegocioCuota;
import negocioimpl.NegocioClienteImpl;
import negocioimpl.NegocioCuentaImpl;
import negocioimpl.NegocioCuotaImpl;
import util.IServletAccion;
import util.Redireccionador;

/**
 * Servlet implementation class GestorCuentaServlet
 */
@WebServlet("/GestorCuentaServlet")
public class GestorCuentaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private Map<String, IServletAccion> acciones = new HashMap<>();
	private INegocioCliente Cliente;
	private INegocioCuenta Cuenta;

	INegocioCuenta negCuenta;
	INegocioCuota negCuota;
	IClienteDao negCliente;
	IMovimientoDao negMovimiento;
	IPrestamoDao negPrestamo;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public GestorCuentaServlet() {
		super();
		// TODO Auto-generated constructor stub
		Cuenta = new NegocioCuentaImpl();
		Cliente = new NegocioClienteImpl();
		negCuenta = new NegocioCuentaImpl();
		negCuota = new NegocioCuotaImpl();
		negCliente = new ClienteDaoImpl();
		negMovimiento = new MovimientoDaoImpl();
		negPrestamo = new PrestamoDaoImpl();

	}

	@Override
	public void init() throws ServletException {

		acciones.put("listarPrestamos", this::listarPrestamos);
		acciones.put("listarMovimientos", this::listarMovimientos);
		acciones.put("listarCuentasPorId", this::listarCuentasPorId);
		acciones.put("nuevaCuenta", this::nuevaCuenta);
		acciones.put("listarCuentas", this::listarCuentas);
		acciones.put("detalleCuenta", this::detalleCuenta);
		acciones.put("cambiarEstadoCuenta", this::cambiarEstadoCuenta);
		acciones.put("editarMovimiento", this::editarMovimiento);
		acciones.put("editarPrestamo", this::editarPrestamo);
		acciones.put("detallePrestamo", this::detallePrestamo);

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

		if (!validarSesion(request, response)) {
			return;
		}

		String accion = request.getParameter("accion");

		if (accion != null && accion.equals("actualizarPrestamo")) {
			editarPrestamo(request, response);
		}

		if (accion != null && accion.equals("detalleCuenta")) {
			detalleCuenta(request, response);
		}
		if (accion != null && accion.equals("actualizarMovimiento")) {
			editarMovimiento(request, response);
		}

		if (accion != null && accion.equals("guardarNuevaCuenta")) {
			nuevaCuenta(request, response);
		}
		if (accion != null && accion.equals("cambiarEstadoCuenta")) {
			cambiarEstadoCuenta(request, response);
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

	private void listarCuentas(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setAttribute("listaCuentas", negCuenta.readAll());

		Redireccionador.irA(request, response, "listarCuentas.jsp");
	}

	private void nuevaCuenta(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException, NumberFormatException {
		String accion = request.getParameter("accion");

		if ("guardarNuevaCuenta".equals(accion)) {

			try {
				int idCliente = Integer.parseInt(request.getParameter("clienteId"));
				String tipoCuentaStr = request.getParameter("tipoCuenta");
				String fechaCreacionStr = request.getParameter("fechaCreacion");
				BigDecimal saldoInicial = new BigDecimal(request.getParameter("montoInicial"));

				int idTipoCuenta = 0;
				if ("Caja de ahorro".equalsIgnoreCase(tipoCuentaStr)) {
					idTipoCuenta = 1;
				} else if ("Cuenta corriente".equalsIgnoreCase(tipoCuentaStr)) {
					idTipoCuenta = 2;
				}
				if (idTipoCuenta == 0) {
					throw new IllegalArgumentException("Tipo de cuenta no válido.");
				}

				Cuenta nuevaCuenta = new Cuenta();
				TipoCuenta tipo = new TipoCuenta();
				Cliente cliente = negCliente.obtenerClientePorId(idCliente);
				tipo.setId(idTipoCuenta);
				tipo.setDescripcion(tipoCuentaStr);
				nuevaCuenta.setCliente(cliente);
				nuevaCuenta.setTipoCuenta(tipo);
				nuevaCuenta.setSaldo(saldoInicial);
				nuevaCuenta.setFechaCreacion(java.sql.Timestamp.valueOf(fechaCreacionStr + " 00:00:00"));
				nuevaCuenta.setEstado(true);

				INegocioCuenta negocioCuenta = new NegocioCuentaImpl();
				negocioCuenta.CrearCuenta(nuevaCuenta);

				request.setAttribute("mensajeExito", "¡Cuenta creada exitosamente!");

			} catch (IllegalArgumentException e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "Datos del formulario inválidos: " + e.getMessage());
			} catch (DataAccessException e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "Error al guardar la cuenta en la base de datos.");
			}

			this.listarCuentas(request, response);

		} else {
			try {
				IClienteDao daoCliente = new ClienteDaoImpl();
				List<Cliente> listaClientes = daoCliente.readAll();
				request.setAttribute("listaClientes", listaClientes);
				request.setAttribute("fechaActual", java.time.LocalDate.now().toString());

				Redireccionador.irA(request, response, "nuevaCuenta.jsp");

			} catch (DataAccessException e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "No se pudieron cargar los datos para el formulario.");
				this.listarCuentas(request, response);
			}
		}
	}

	private void listarPrestamos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		IPrestamoDao daoPrestamo = new PrestamoDaoImpl();
		List<Prestamo> listaPrestamo = daoPrestamo.readAll();

		request.setAttribute("listaPrestamos", listaPrestamo);
		Redireccionador.irA(request, response, "listarPrestamos.jsp");

	}

	private void editarPrestamo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String accion = request.getParameter("accion");
		ICuotaDao cuotas = new CuotaDaoImpl();

		if ("actualizarPrestamo".equals(accion)) {

			try {
				int idPrestamo = Integer.parseInt(request.getParameter("id_prestamo"));
				String importeAPagarStr = request.getParameter("importeAPagar");
				String plazoMesesStr = request.getParameter("plazoMeses");
				String montoPorCuotaStr = request.getParameter("montoPorCuota");
				String nuevoEstado = request.getParameter("estadoAutorizacion");

				Prestamo prestamoAEditar = negPrestamo.obtenerPrestamoPorId(idPrestamo);

				if (prestamoAEditar != null) {
					BigDecimal importeAPagar = new BigDecimal(importeAPagarStr);
					int plazoMeses = Integer.parseInt(plazoMesesStr);
					BigDecimal montoPorCuota = new BigDecimal(montoPorCuotaStr);

					prestamoAEditar.setImporteAPagar(importeAPagar);
					prestamoAEditar.setPlazoMeses(plazoMeses);
					prestamoAEditar.setMontoPorCuota(montoPorCuota);
					prestamoAEditar.setEstadoAutorizacion(nuevoEstado);

					boolean actualizado = negPrestamo.editarPrestamo(prestamoAEditar);

					if (actualizado && "Aprobado".equals(nuevoEstado)) {
						if (!cuotas.existenCuotasParaPrestamo(idPrestamo)) {
							negPrestamo.generarCuotasParaPrestamo(idPrestamo);
						}
					}

					if (actualizado) {
						request.setAttribute("mensajeExito", "¡Préstamo actualizado correctamente!");
					} else {
						request.setAttribute("mensajeError", "No se pudo actualizar el préstamo.");
					}
				} else {
					request.setAttribute("mensajeError", "No se encontró el préstamo a editar.");
				}

			} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "Error al procesar la actualización: " + e.getMessage());
			}
			listarPrestamos(request, response);

		} else {
			try {
				int idPrestamo = Integer.parseInt(request.getParameter("id"));
				Prestamo prestamo = negPrestamo.obtenerPrestamoPorId(idPrestamo);

				request.setAttribute("prestamo", prestamo);

				Redireccionador.irA(request, response, "editarPrestamo.jsp");

			} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "ID de préstamo no válido o no encontrado.");
				listarPrestamos(request, response);
			}
		}
	}

	private void detallePrestamo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int idPrestamo = Integer.parseInt(request.getParameter("id"));
		request.setAttribute("prestamo", negPrestamo.obtenerPrestamoPorId(idPrestamo));
		Prestamo p = negPrestamo.obtenerPrestamoPorId(idPrestamo);
		request.setAttribute("cliente", negCliente.obtenerClientePorId(p.getId_cliente()));
		List<Cuotas> listaCuotas = negCuota.obtenerCuotasPorIdPrestamo(idPrestamo);
		request.setAttribute("listaCuotas", listaCuotas);
		Redireccionador.irA(request, response, "detallePrestamos.jsp");

	}

	private void listarMovimientos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		IMovimientoDao daoMovimiento = new MovimientoDaoImpl();
		List<Movimiento> listaMovimiento = daoMovimiento.readAll();

		request.setAttribute("listaMovimientos", listaMovimiento);

		Redireccionador.irA(request, response, "listarMovimientos.jsp");

	}

	private void editarMovimiento(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String accion = request.getParameter("accion");

		if ("actualizarMovimiento".equals(accion)) {

			try {
				int idMovimiento = Integer.parseInt(request.getParameter("id_movimiento"));
				String detalle = request.getParameter("detalle");
				BigDecimal importe = new BigDecimal(request.getParameter("importe"));
				int idTipoMovimiento = Integer.parseInt(request.getParameter("id_tipoMovimiento"));

				Movimiento movimientoAEditar = negMovimiento.buscarMovPorId(idMovimiento);

				if (movimientoAEditar != null) {
					movimientoAEditar.setDescripcion(detalle);
					movimientoAEditar.setMonto(importe);

					TipoMovimiento tipoMov = new TipoMovimiento();
					tipoMov.setId(idTipoMovimiento);
					movimientoAEditar.setTipoMovimiento(tipoMov);

					boolean actualizado = negMovimiento.editarMovimiento(movimientoAEditar);

					if (actualizado) {
						request.setAttribute("mensajeExito", "Movimiento actualizado correctamente");
					} else {
						request.setAttribute("mensajeError", "No se pudo actualizar el movimiento.");
					}
				} else {
					request.setAttribute("mensajeError", "No se encontró el movimiento a editar.");
				}
			} catch (NumberFormatException e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "Error en el formato de los datos numéricos ingresados.");
			} catch (DataAccessException e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "Error al acceder a la base de datos.");
			}
			IMovimientoDao daoMovimiento = new MovimientoDaoImpl();
			List<Movimiento> listaMovimiento = daoMovimiento.readAll();
			request.setAttribute("listaMovimientos", listaMovimiento);
			Redireccionador.irA(request, response, "listarMovimientos.jsp");

		} else {
			try {
				int idMov = Integer.parseInt(request.getParameter("id"));
				Movimiento M = negMovimiento.buscarMovPorId(idMov);

				request.setAttribute("movimiento", M);
				request.setAttribute("listaTiposMovimiento", negMovimiento.readAllTMov());

				Redireccionador.irA(request, response, "editarMovimiento.jsp");

			} catch (NumberFormatException e) {
				e.printStackTrace();
				request.setAttribute("mensajeError", "ID de movimiento no válido.");
				IMovimientoDao daoMovimiento = new MovimientoDaoImpl();
				List<Movimiento> listaMovimiento = daoMovimiento.readAll();
				request.setAttribute("listaMovimientos", listaMovimiento);
				Redireccionador.irA(request, response, "listarMovimientos.jsp");
			}
		}
	}

	private void listarCuentasPorId(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Cliente cliente = null;
		List<Cuenta> cuentas;
		cliente = Cliente.obtenerClientePorUsuario((Usuario) request.getSession().getAttribute("usuario"));
		cuentas = Cuenta.CuentasPorCliente(cliente.getId());
		request.setAttribute("cuentasDelCliente", cuentas);

		Redireccionador.irC(request, response, "/cliente/verCuentas.jsp");

	}

	private void detalleCuenta(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int idCuenta = Integer.parseInt(request.getParameter("id"));
		String accion = request.getParameter("idCliente");
		if (accion == null) {
			request.setAttribute("movimientosCuenta", negMovimiento.leerMovPorCuenta(idCuenta));

			request.setAttribute("cuentaDetalle", negCuenta.obtenerCuentaPorId(idCuenta));

			Redireccionador.irC(request, response, "/cliente/detalleCuenta.jsp");

		}
		int idCliente = Integer.parseInt(request.getParameter("idCliente"));

		request.setAttribute("movimientos", negMovimiento.leerMovPorCuenta(idCuenta));

		request.setAttribute("cuenta", negCuenta.obtenerCuentaPorId(idCuenta));
		INegocioCliente negocioCliente = new NegocioClienteImpl();
		Cliente clienteEncontrado = negocioCliente.obtenerClientePorId(idCliente);

		request.setAttribute("cliente", clienteEncontrado);

		Redireccionador.irA(request, response, "detalleCuentas.jsp");

	}

	private void cambiarEstadoCuenta(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			int idCuenta = Integer.parseInt(request.getParameter("idCuenta"));
			String accion = request.getParameter("action");

			boolean exito = false;
			String mensaje = "";

			if ("bloquear".equalsIgnoreCase(accion)) {
				exito = negCuenta.darBajaCuenta(idCuenta);
				mensaje = exito ? "Cuenta dada de baja correctamente." : "Error al dar de baja la cuenta.";
			} else if ("activar".equalsIgnoreCase(accion)) {
				exito = negCuenta.activarCuenta(idCuenta);
				mensaje = exito ? "Cuenta activada correctamente." : "Error al activar la cuenta.";
			} else {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción no válida.");
				return;
			}

			Cuenta cuenta = negCuenta.obtenerCuentaPorId(idCuenta);
			Cliente cliente = negCliente.obtenerClientePorIdCuenta(idCuenta);

			request.setAttribute("cuenta", cuenta);
			request.setAttribute("cliente", cliente);
			request.setAttribute("alerta", mensaje);

			Redireccionador.irA(request, response, "detalleCuentas.jsp");

		} catch (NumberFormatException e) {
			e.printStackTrace();
			response.sendRedirect("error.jsp?msg=parámetro_incorrecto");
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

}
