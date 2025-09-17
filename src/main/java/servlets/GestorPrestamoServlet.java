package servlets;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.IPrestamoDao;
import daoimpl.PrestamoDaoImpl;
import entidades.Cliente;
import entidades.Cuenta;
import entidades.Prestamo;
import entidades.ReporteEstadoPrestamosDTO;
import entidades.Usuario;
import excepciones.DataAccessException;
import negocio.INegocioCliente;
import negocio.INegocioCuenta;
import negocio.INegocioCuota;
import negocio.INegocioPrestamo;
import negocioimpl.NegocioClienteImpl;
import negocioimpl.NegocioCuentaImpl;
import negocioimpl.NegocioCuotaImpl;
import negocioimpl.NegocioPrestamoImpl;
import util.IServletAccion;
import util.Redireccionador;

/**
 * Servlet implementation class GestorPrestamoServlet
 */

@WebServlet("/GestorPrestamoServlet")
public class GestorPrestamoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Map<String, IServletAccion> acciones = new HashMap<>();
	private INegocioCuenta negCuenta;
	private INegocioCliente negCliente;
	private INegocioPrestamo negPrestamo;
	private INegocioCuota negCuota;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public GestorPrestamoServlet() {
		super();

		acciones = new HashMap<>();
		negCuota = new NegocioCuotaImpl();
		negPrestamo = new NegocioPrestamoImpl();
		negCuenta = new NegocioCuentaImpl();
		negCliente = new NegocioClienteImpl();
	}

	@Override
	public void init() throws ServletException {

		acciones.put("listarPrestamosDeCliente", this::listarPrestamosDeCliente);
		acciones.put("formulariopedirPrestamo", this::formulariopedirPrestamo);
		acciones.put("solicitudPrestamo", this::solicitudPrestamo);
		acciones.put("pagarCuota", this::pagarCuota);
		acciones.put("confirmarPagoCuota", this::confirmarPagoCuota);
		acciones.put("cancelarPrestamo", this::cancelarPrestamo);
		acciones.put("rechazarPrestamo", this::rechazarPrestamo);
		acciones.put("aprobarPrestamo", this::aprobarPrestamo);
		acciones.put("confirmarCancelacionTotal", this::confirmarCancelacionTotal);
	    acciones.put("generarReporteEstadoPrestamos", this::generarReporteEstadoPrestamos);


	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		manejarAccion(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doGet(request, response);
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

	private void listarPrestamosDeCliente(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		Cliente cliente = null;
		cliente = negCliente.obtenerClientePorUsuario((Usuario) request.getSession().getAttribute("usuario"));
		IPrestamoDao daoPrestamo = new PrestamoDaoImpl();
		List<Prestamo> listaPrestamo = daoPrestamo.obtenerPrestamoPorCliente(cliente.getId());

		request.setAttribute("listaMisPrestamos", listaPrestamo);
		Redireccionador.irC(request, response, "/cliente/misPrestamos.jsp");
	}

	private void formulariopedirPrestamo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<Cuenta> cuentas;
		Cliente cliente = null;
		cliente = negCliente.obtenerClientePorUsuario((Usuario) request.getSession().getAttribute("usuario"));
		cuentas = negCuenta.CuentasPorCliente(cliente.getId());
		request.setAttribute("listaCuentas", cuentas);
		Redireccionador.irC(request, response, "/cliente/prestamosCliente.jsp");

	}

	private void solicitudPrestamo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<Cuenta> cuentas;
		Cliente cliente = null;
		cliente = negCliente.obtenerClientePorUsuario((Usuario) request.getSession().getAttribute("usuario"));
		cuentas = negCuenta.CuentasPorCliente(cliente.getId());
		request.setAttribute("listaCuentas", cuentas);

		try {

			int idCuentaDestino = Integer.parseInt(request.getParameter("idCuentaDestino"));
			BigDecimal importePedido = new BigDecimal(request.getParameter("importePedido"));
			int meses = Integer.parseInt(request.getParameter("meses"));

			BigDecimal tasaInteres = BigDecimal.ZERO;
			switch (meses) {
			case 6:
				tasaInteres = new BigDecimal("0.25");
				break;
			case 12:
				tasaInteres = new BigDecimal("0.50");
				break;
			case 18:
				tasaInteres = new BigDecimal("1.00");
				break;
			case 24:
				tasaInteres = new BigDecimal("1.50");
				break;
			case 36:
				tasaInteres = new BigDecimal("2.00");
				break;
			default:
				throw new IllegalArgumentException("Plazo en meses no válido.");
			}

			BigDecimal importeAPagar = importePedido.multiply(BigDecimal.ONE.add(tasaInteres));

			BigDecimal montoPorCuota = importeAPagar.divide(new BigDecimal(meses), 2, RoundingMode.HALF_UP);

			Prestamo nuevoPrestamo = new Prestamo();
			nuevoPrestamo.setId_cliente(cliente.getId());
			nuevoPrestamo.setId_cuenta(idCuentaDestino);
			nuevoPrestamo.setFechaSolicitud(new Date(System.currentTimeMillis()));
			nuevoPrestamo.setImportePedido(importePedido);
			nuevoPrestamo.setImporteAPagar(importeAPagar);
			nuevoPrestamo.setPlazoMeses(meses);
			nuevoPrestamo.setCantidadCuotas(meses);
			nuevoPrestamo.setMontoPorCuota(montoPorCuota);
			nuevoPrestamo.setCuotasPagadas(0);
			nuevoPrestamo.setEstadoAutorizacion("Pendiente");
			nuevoPrestamo.setEstado(true);

			boolean solicitado = negPrestamo.insertarPrestamo(nuevoPrestamo);

			if (solicitado) {
				request.setAttribute("mensajeExito",
						"¡Tu solicitud de préstamo ha sido enviada! Será revisada por un administrador.");
				listarPrestamosDeCliente(request, response);

			} else {
				request.setAttribute("mensajeError", "No se pudo procesar tu solicitud de préstamo.");
				listarPrestamosDeCliente(request, response);

			}

		} catch (NumberFormatException e) {
			e.printStackTrace();
			request.setAttribute("mensajeError", "Error en el formato de los datos ingresados.");
			request.setAttribute("listaCuentas", cuentas);
			Redireccionador.irC(request, response, "/cliente/inicio.jsp");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("mensajeError", "Ocurrió un error inesperado: " + e.getMessage());
			Redireccionador.irC(request, response, "/cliente/inicio.jsp");

		}
	}

	private void pagarCuota(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<Cuenta> cuentas;
		Cliente cliente = null;
		cliente = negCliente.obtenerClientePorUsuario((Usuario) request.getSession().getAttribute("usuario"));
		cuentas = negCuenta.CuentasPorCliente(cliente.getId());
		request.setAttribute("cuentasDelCliente", cuentas);

		int idPrestamo = Integer.parseInt(request.getParameter("idPrestamo").toString());
		request.setAttribute("prestamo", negPrestamo.obtenerPrestamoPorId(idPrestamo));

		request.setAttribute("proximaCuota", negCuota.obetenerProximaCuota(idPrestamo));

		Redireccionador.irC(request, response, "/cliente/pagarCuota.jsp");

	}

	private void cancelarPrestamo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		List<Cuenta> cuentas;
		Cliente cliente = null;
		cliente = negCliente.obtenerClientePorUsuario((Usuario) request.getSession().getAttribute("usuario"));
		cuentas = negCuenta.CuentasPorCliente(cliente.getId());
		request.setAttribute("cuentasDelCliente", cuentas);

		int idPrestamo = Integer.parseInt(request.getParameter("idPrestamo").toString());
		request.setAttribute("prestamo", negPrestamo.obtenerPrestamoPorId(idPrestamo));

		request.setAttribute("saldoPendiente", negCuota.obtenerDeudaTotal(idPrestamo));

		Redireccionador.irC(request, response, "/cliente/cancelarPrestamo.jsp");

	}

	private void confirmarCancelacionTotal(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			int idPrestamo = Integer.parseInt(request.getParameter("idPrestamo"));
			int idCuentaDebito = Integer.parseInt(request.getParameter("idCuentaDebito"));

			INegocioPrestamo negPrestamo = new NegocioPrestamoImpl();
			boolean exito = negPrestamo.cancelarPrestamoCompleto(idPrestamo, idCuentaDebito);

			if (exito) {
				request.setAttribute("mensajeExito", "¡El préstamo ha sido cancelado exitosamente!");
			}
		} catch (DataAccessException e) {
			request.setAttribute("mensajeError", "No se pudo cancelar el préstamo: " + e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("mensajeError", "Ocurrió un error inesperado.");
		}

		listarPrestamosDeCliente(request, response);
	}

	private void confirmarPagoCuota(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			int idCuota = Integer.parseInt(request.getParameter("idCuota"));
			int idCuentaDebito = Integer.parseInt(request.getParameter("idCuentaDebito"));

			INegocioCuota negCuota = new NegocioCuotaImpl();
			boolean exito = negCuota.pagarCuota(idCuota, idCuentaDebito);

			if (exito) {
				request.setAttribute("mensajeExito", "La cuota ha sido pagada exitosamente");
			}

		} catch (DataAccessException e) {
			request.setAttribute("mensajeError", "No se pudo pagar la cuota: " + e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("mensajeError", "Ocurrió un error inesperado.");
		}

		listarPrestamosDeCliente(request, response);
	}

	private void mostrarListaPrestamos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		IPrestamoDao daoPrestamo = new PrestamoDaoImpl();
		List<Prestamo> listaPrestamo = daoPrestamo.readAll();

		request.setAttribute("listaPrestamos", listaPrestamo);
		Redireccionador.irA(request, response, "listarPrestamos.jsp");

	}

	private void aprobarPrestamo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int idPrestamo = Integer.parseInt(request.getParameter("idPrestamo"));
		INegocioCuota cuotas = new NegocioCuotaImpl();
		if (negPrestamo.aprobarPrestamo(idPrestamo)) {

			if (!cuotas.existenCuotasParaPrestamo(idPrestamo)) {
				negPrestamo.generarCuotasParaPrestamo(idPrestamo);
				request.setAttribute("mensajeExito", "Las cuotas fueron generadas exitosamente");
			}
			mostrarListaPrestamos(request, response);

		}

	}

	private void rechazarPrestamo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int idPrestamo = Integer.parseInt(request.getParameter("idPrestamo"));
		if (negPrestamo.rechazarPrestamo(idPrestamo)) {
			request.setAttribute("mensajeExito", "Prestamo rechazado exitosamente.");
			mostrarListaPrestamos(request, response);
		}

	}

	protected void generarReporteEstadoPrestamos(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    try {
	        String fechaDesde = request.getParameter("fechaDesde");
	        String fechaHasta = request.getParameter("fechaHasta");

	        IPrestamoDao prestamoDao = new PrestamoDaoImpl();
	        List<ReporteEstadoPrestamosDTO> resultado = prestamoDao.generarReporteEstadoPrestamos(fechaDesde, fechaHasta);

	        request.setAttribute("reporteGenerado", true);
	        request.setAttribute("tituloReporte", "Estado de Préstamos");
	        request.setAttribute("fechaDesdeParam", fechaDesde);
	        request.setAttribute("fechaHastaParam", fechaHasta);
	        request.setAttribute("listaResultados", resultado);

	        request.setAttribute("rutaResultadoJSP", "_resultadoEstadoPrestamos.jsp");

	    } catch (Exception e) {
	        e.printStackTrace();
	        request.setAttribute("mensajeError", "No se pudo generar el reporte de estado de préstamos.");
	    }

	    Redireccionador.irA(request, response, "Reportes.jsp");
	}

}
