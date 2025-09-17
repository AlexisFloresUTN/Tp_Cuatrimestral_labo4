package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class AdministradorDeConexiones {

	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	//private static final String URL = "jdbc:mysql://localhost:3306/HomeBanking";
	private static final String URL = "jdbc:mysql://localhost:3306/homebanking";
	private static final String USER = "root";
	private static final String PASS = "ROOT";
	//private static final String PASS = "root";

	public static Connection obtenerConexion() throws SQLException {
		try {
			Class.forName(DRIVER);
		} catch (ClassNotFoundException e) {
			throw new SQLException("Error de base de datos: No se encontró el driver JDBC.", e);
		}

		return DriverManager.getConnection(URL, USER, PASS);
	}
}