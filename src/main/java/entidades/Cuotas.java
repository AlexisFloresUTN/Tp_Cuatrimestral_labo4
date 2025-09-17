package entidades;

import java.math.BigDecimal;
import java.sql.Date;

public class Cuotas {
	private int idCuota;
	private int idPrestamo;
	private int numeroCuota;
	private BigDecimal montoCuota;
	private Date fechaPago;
	boolean estadoPago;

    public Cuotas() {
        this.estadoPago = true;
    }

	public Cuotas(int idCuota, int idPrestamo, int numeroCuota, BigDecimal montoCuota, Date fechaPago,
			boolean estadoPago) {
		super();
		this.idCuota = idCuota;
		this.idPrestamo = idPrestamo;
		this.numeroCuota = numeroCuota;
		this.montoCuota = montoCuota;
		this.fechaPago = fechaPago;
		this.estadoPago = estadoPago;
	}

	public int getIdCuota() {
		return idCuota;
	}
	public void setIdCuota(int idCuota) {
		this.idCuota = idCuota;
	}
	public int getIdPrestamo() {
		return idPrestamo;
	}
	public void setIdPrestamo(int idPrestamo) {
		this.idPrestamo = idPrestamo;
	}
	public int getNumeroCuota() {
		return numeroCuota;
	}
	public void setNumeroCuota(int numeroCuota) {
		this.numeroCuota = numeroCuota;
	}
	public BigDecimal getMontoCuota() {
		return montoCuota;
	}
	public void setMontoCuota(BigDecimal montoCuota) {
		this.montoCuota = montoCuota;
	}
	public Date getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}
	public boolean isEstadoPago() {
		return estadoPago;
	}
	public void setEstadoPago(boolean estadoPago) {
		this.estadoPago = estadoPago;
	}

}
