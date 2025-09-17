package daoimpl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import dao.ITransferenciaDao;
import entidades.Transferencia;
import excepciones.DataAccessException;
import util.AdministradorDeConexiones;

public class TransferenciaDaoImpl implements ITransferenciaDao {

	private static final String PROCEDIMIENTO_INSERTAR = "{ CALL Realizar_transferencia(?, ?, ?, ?) }";

	@Override
	public List<Transferencia> readAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean insert(Transferencia transferencia) {
	    try (Connection conn = AdministradorDeConexiones.obtenerConexion();
	         CallableStatement stmt = conn.prepareCall(PROCEDIMIENTO_INSERTAR)) {

	        stmt.setInt(1, transferencia.getCuentaOrigen().getId());
	        stmt.setInt(2, transferencia.getCuentaDestino().getId());
	        stmt.setBigDecimal(3, transferencia.getImporte());
	        stmt.setString(4, transferencia.getConcepto());

	        stmt.execute();
	        return true;

	    } catch (SQLException e) {
	        throw new DataAccessException("Error al insertar la transferencia.", e);
	    }
	}

}
