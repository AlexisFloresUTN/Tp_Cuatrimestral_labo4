package daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.ITipoCuentaDao;
import entidades.TipoCuenta;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class TipoCuentaDaoImpl implements ITipoCuentaDao {

	private static final String OBTENER_TIPO_CUENTA_POR_ID = "SELECT ID_TipoCuenta, Descripcion FROM TiposDeCuenta WHERE ID_TipoCuenta = ?";
	private static final String LEER_TODAS = "SELECT ID_TipoCuenta, Descripcion FROM TiposDeCuenta ORDER BY Descripcion";


	@Override
	public TipoCuenta ObtenerTipoCuentaPorId(int id) {
	    TipoCuenta tipoCuenta = null;

	    try (
	        Connection conn = AdministradorDeConexiones.obtenerConexion();
	        PreparedStatement stmt = conn.prepareStatement(OBTENER_TIPO_CUENTA_POR_ID)
	    ) {
	        stmt.setInt(1, id);

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                tipoCuenta = new TipoCuenta();
	                tipoCuenta.setId(rs.getInt("ID_TipoCuenta"));
	                tipoCuenta.setDescripcion(rs.getString("Descripcion"));
	            }
	        }
	    } catch (SQLException e) {
	        throw new DataAccessException("Error al obtener tipo de cuenta por ID.", e);
	    }

	    return tipoCuenta;
	}



	@Override
	public List<TipoCuenta> readAll() {
	    List<TipoCuenta> lista = new ArrayList<>();

	    try (
	        Connection conn = AdministradorDeConexiones.obtenerConexion();
	        PreparedStatement stmt = conn.prepareStatement(LEER_TODAS);
	        ResultSet rs = stmt.executeQuery()
	    ) {
	        while (rs.next()) {
	            TipoCuenta tipo = new TipoCuenta();
	            tipo.setId(rs.getInt("ID_TipoCuenta"));
	            tipo.setDescripcion(rs.getString("Descripcion"));
	            lista.add(tipo);
	        }
	    } catch (SQLException e) {
	        throw new DataAccessException("Error al leer tipos de cuenta.", e);
	    }

	    return lista;
	}





}
