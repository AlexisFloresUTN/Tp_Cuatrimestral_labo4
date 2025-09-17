package servlets;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidades.ReporteDTO;
import negocio.INegocioMovimiento;
import negocioimpl.NegocioMovimientoImpl;
import util.IServletAccion;
import util.Redireccionador;

/**
 * Servlet implementation class GestorMovimientoServlet
 */
@WebServlet("/GestorMovimientoServlet")
public class GestorMovimientoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private Map<String, IServletAccion> acciones = new HashMap<>();

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public GestorMovimientoServlet() {
		super();
		acciones = new HashMap<>();
	}

	@Override
	public void init() throws ServletException {

		acciones.put("Reportes", this::Reportes);
		acciones.put("generarReportesIngresosEgresos", this::generarReportesIngresosEgresos);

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

	protected void Reportes(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Redireccionador.irA(request, response, "Reportes.jsp");

	}

	protected void generarReportesIngresosEgresos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			String fechaDesde = request.getParameter("fechaDesde");
			String fechaHasta = request.getParameter("fechaHasta");

			INegocioMovimiento mov = new NegocioMovimientoImpl();
			ReporteDTO reporte = mov.generarReporteIngresosEgresos(fechaDesde, fechaHasta);

			request.setAttribute("reporteGenerado", true);
			request.setAttribute("tituloReporte", "Ingresos y Egresos");
			request.setAttribute("fechaDesdeParam", fechaDesde);
			request.setAttribute("fechaHastaParam", fechaHasta);
			request.setAttribute("reporte", reporte);

			request.setAttribute("rutaResultadoJSP", "_resultadoIngresosEgresos.jsp");

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("mensajeError", "No se pudo generar el reporte.");
		}

		Redireccionador.irA(request, response, "Reportes.jsp");
	}
}
