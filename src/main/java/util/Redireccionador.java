package util;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Redireccionador {

	public static void irA(HttpServletRequest request, HttpServletResponse response, String jsp)
			throws ServletException, IOException {

		request.setAttribute("contenido", jsp);
		request.getRequestDispatcher("/admin/homeAdmin.jsp").forward(request, response);
	}

	public static void irC(HttpServletRequest request, HttpServletResponse response, String jsp)
			throws ServletException, IOException {
		request.setAttribute("contenido", jsp);
		request.getRequestDispatcher("/cliente/homeCliente.jsp").forward(request, response);
	}

}
