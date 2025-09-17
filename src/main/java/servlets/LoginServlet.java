package servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entidades.Usuario;
import negocio.INegocioUsuario;
import negocioimpl.NegocioUsuarioImpl;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private INegocioUsuario negUsuario;
	@SuppressWarnings("unused")
	private Usuario usr;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public LoginServlet() {
		super();

		negUsuario = new NegocioUsuarioImpl();
		usr = null;

	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String nombreUsuario = request.getParameter("txtUsuario");
		String pswrd = request.getParameter("txtPassword");

		if (request.getParameter("btnEnviar") != null) {
			Usuario usr = negUsuario.obtenerUsuarioPorCredenciales(nombreUsuario, pswrd);
			if (usr == null) {
				request.setAttribute("error", "Usuario o contraseña incorrectos");
				request.getRequestDispatcher("/login.jsp").forward(request, response);
				return;
			}

			HttpSession session = request.getSession();
			session.setAttribute("usuario", usr);

			switch (usr.getTipoUsuario().getId()) {
			case 1:
				response.sendRedirect("HomeClienteServlet?accion=inicio");
				break;
			case 2:
				request.getRequestDispatcher("admin/homeAdmin.jsp").forward(request, response);
				break;
			default:
				request.setAttribute("error", "Tipo de usuario no reconocido");
				request.getRequestDispatcher("/login.jsp").forward(request, response);
				break;
			}
		}
	}

}
