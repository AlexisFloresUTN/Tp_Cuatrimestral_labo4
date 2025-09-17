package entidades;

import java.math.BigDecimal;
import java.util.Date;

public class Cuenta {
	private int id;
	private Cliente cliente;
	private TipoCuenta tipoCuenta;
	private String numeroCuenta;
	private String CBU;
	private BigDecimal saldo;
	private Date fechaCreacion;
	private boolean estado;

	public Cuenta() {
		this.estado = true;
	}

	public Cuenta(int id, Cliente cliente, TipoCuenta tipoCuenta, String numeroCuenta, String CBU, BigDecimal saldo,
			boolean estado, Date fechaCreacion) {
		this.id = id;
		this.cliente = cliente;
		this.tipoCuenta = tipoCuenta;
		this.numeroCuenta = numeroCuenta;
		this.CBU = CBU;
		this.saldo = saldo;
		this.estado = estado;
		this.fechaCreacion = fechaCreacion;
	}

	// Getters y setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public TipoCuenta getTipoCuenta() {
		return tipoCuenta;
	}

	public void setTipoCuenta(TipoCuenta tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

	public String getNumeroCuenta() {
		return numeroCuenta;
	}

	public void setNumeroCuenta(String numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public String getCBU() {
		return CBU;
	}

	public void setCBU(String CBU) {
		this.CBU = CBU;
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	public boolean getEstado() {
		return this.estado;
	}
}
