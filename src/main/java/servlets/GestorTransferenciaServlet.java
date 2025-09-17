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

import entidades.Cliente;
import entidades.Cuenta;
import entidades.Transferencia;
import entidades.Usuario;
import negocio.INegocioCliente;
import negocio.INegocioCuenta;
import negocio.INegocioTransferencia;
import negocioimpl.NegocioClienteImpl;
import negocioimpl.NegocioCuentaImpl;
import negocioimpl.NegocioTransferenciaImpl;
import util.IServletAccion;
import util.Redireccionador;



@WebServlet("/GestorTransferenciaServlet")
public class GestorTransferenciaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;


    private INegocioCuenta negCuenta;
    private INegocioCliente negCliente;
    private INegocioTransferencia negTransferencia;


    private Map<String, IServletAccion> accionesGet = new HashMap<>();
    private Map<String, IServletAccion> accionesPost = new HashMap<>();


    public GestorTransferenciaServlet() {
        super();
        negCuenta = new NegocioCuentaImpl();
        negTransferencia = new NegocioTransferenciaImpl();
        negCliente = new NegocioClienteImpl();
    }

    @Override
    public void init() throws ServletException {

        accionesGet.put("iniciar", this::mostrarFormularioTransferencia);

        accionesPost.put("verificar", this::verificarTransferencia);

        accionesPost.put("confirmarYRealizar", this::confirmarYRealizarTransferencia);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!validarSesion(request, response)) {
			return;
		}

        String accion = request.getParameter("accion");
        IServletAccion comando = accionesGet.get(accion);
        if (comando != null) {
            comando.execute(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción GET no válida para transferencias.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (!validarSesion(request, response)) {
			return;
		}

        String accion = request.getParameter("accion");
        IServletAccion comando = accionesPost.get(accion);
        if (comando != null) {
            comando.execute(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Acción POST no válida para transferencias.");
        }
    }


    private void mostrarFormularioTransferencia(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    	Usuario usuarioLogueado = (Usuario) request.getSession().getAttribute("usuario");

    	Cliente clienteLogueado = negCliente.obtenerClientePorUsuario(usuarioLogueado);

        List<Cuenta> cuentas = negCuenta.CuentasPorCliente(clienteLogueado.getId());


        request.setAttribute("cuentasDelCliente", cuentas);

        Redireccionador.irC(request, response, "nuevaTransferencia.jsp");
    }




    private void verificarTransferencia(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int idCuentaOrigen = Integer.parseInt(request.getParameter("idCuentaOrigen"));
        String cbuDestino = request.getParameter("cbuCuentaDestino");
        String montoStr = request.getParameter("monto");
        BigDecimal monto = new BigDecimal(montoStr);
        String concepto = request.getParameter("concepto");


        Cuenta cuentaOrigen = negCuenta.obtenerCuentaPorId(idCuentaOrigen);

        if (cuentaOrigen.getSaldo().compareTo(monto) < 0) {
            request.setAttribute("error", "Saldo insuficiente en la cuenta de origen.");

            this.mostrarFormularioTransferencia(request, response);

            return;
        }

        Cuenta cuentaDestino = negCuenta.obtenerCuentaPorCbu(cbuDestino);
        if (cuentaDestino == null) {
            request.setAttribute("error", "El CBU de destino no existe o es inválido.");

            this.mostrarFormularioTransferencia(request, response);
            return;
        }


        /// arreglar que solo se pueda transferir a cuenta con mismo tipo de cambio

        if (cuentaOrigen.getTipoCuenta().getId() != cuentaDestino.getTipoCuenta().getId()) {
            request.setAttribute("error", "Solo se permiten transferencias entre cuentas del mismo tipo (por ejemplo, ambas en pesos o ambas en dólares).");
            this.mostrarFormularioTransferencia(request, response);
            return;
        }

        // -----

        /// no seteo los id de movimientos  ya que se setea automaticamente en la db cuando se crean los movimientos
        Transferencia transferencia = new Transferencia();

        transferencia.setCuentaOrigen(cuentaOrigen);
        transferencia.setCuentaDestino(cuentaDestino);
        transferencia.setImporte(monto);
        transferencia.setConcepto(concepto);

        request.setAttribute("transferencia", transferencia);

        Redireccionador.irC(request, response, "confirmarTransferencia.jsp");

    }


    private void confirmarYRealizarTransferencia(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int idCuentaOrigen = Integer.parseInt(request.getParameter("idCuentaOrigen"));
        String cbuDestino = request.getParameter("cbuCuentaDestino");
        BigDecimal monto = new BigDecimal(request.getParameter("monto"));
        String concepto = request.getParameter("concepto");

        Cuenta cuentaOrigen = negCuenta.obtenerCuentaPorId(idCuentaOrigen);
        Cuenta cuentaDestino = negCuenta.obtenerCuentaPorCbu(cbuDestino);

        Transferencia transferencia = new Transferencia();
        transferencia.setCuentaOrigen(cuentaOrigen);
        transferencia.setCuentaDestino(cuentaDestino);
        transferencia.setImporte(monto);
        transferencia.setConcepto(concepto);

        boolean exito = negTransferencia.realizarTransferencia(transferencia);

        if (exito) {
        	response.sendRedirect(request.getContextPath() + "/HomeClienteServlet?accion=inicio&msg=transferencia_ok");

        } else {
            request.setAttribute("error", "Ocurrió un error inesperado y la transferencia no pudo completarse.");
            mostrarFormularioTransferencia(request, response);
        }
    }





    private boolean validarSesion(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return false;
        }
        return true;
    }
}