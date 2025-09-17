package entidades;

import java.math.BigDecimal;
import java.util.Date;

public class Transferencia {

	private int id;

	private Cuenta cuentaOrigen;
	private Cuenta cuentaDestino;

	private BigDecimal importe;
	private Date fecha;
	private String concepto;

	private Movimiento debito;
	private Movimiento credito;


	public int getId() {
		return id;
	}
	public Cuenta getCuentaOrigen() {
		return cuentaOrigen;
	}
	public Cuenta getCuentaDestino() {
		return cuentaDestino;
	}
	public BigDecimal getImporte() {
		return importe;
	}
	public Date getFecha() {
		return fecha;
	}
	public String getConcepto() {
		return concepto;
	}
	public Movimiento getDebito() {
		return debito;
	}
	public Movimiento getCredito() {
		return credito;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setCuentaOrigen(Cuenta cuentaOrigen) {
		this.cuentaOrigen = cuentaOrigen;
	}
	public void setCuentaDestino(Cuenta cuentaDestino) {
		this.cuentaDestino = cuentaDestino;
	}
	public void setImporte(BigDecimal importe) {
		this.importe = importe;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}
	public void setDebito(Movimiento debito) {
		this.debito = debito;
	}
	public void setCredito(Movimiento credito) {
		this.credito = credito;
	}


}
