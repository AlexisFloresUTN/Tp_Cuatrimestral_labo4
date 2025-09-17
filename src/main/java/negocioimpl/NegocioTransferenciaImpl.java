package negocioimpl;

import dao.ITransferenciaDao;
import daoimpl.TransferenciaDaoImpl;
import entidades.Transferencia;
import negocio.INegocioTransferencia;

public class NegocioTransferenciaImpl implements INegocioTransferencia{

		ITransferenciaDao transferenciaDao;

		public NegocioTransferenciaImpl() {

			transferenciaDao = new TransferenciaDaoImpl();
		}

	@Override
	public boolean realizarTransferencia(Transferencia transferencia) {

		return  transferenciaDao.insert(transferencia);
	}

}
