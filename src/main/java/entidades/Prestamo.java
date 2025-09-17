package entidades;

import java.math.BigDecimal;

public class Prestamo {
	private int id_prestamo;
	private int id_cliente;
	private int id_cuenta;
	private java.sql.Date fechaSolicitud;
	private BigDecimal importePedido;
	private BigDecimal importeAPagar;
	private int plazoMeses;
	private BigDecimal montoPorCuota;
	private int cantidadCuotas;
	private int cuotasPagadas;
	private String estadoAutorizacion;
	private boolean estado;

	public Prestamo() {
	}

	public int getId_prestamo() {
		return id_prestamo;
	}

	public void setId_prestamo(int id_prestamo) {
		this.id_prestamo = id_prestamo;
	}

	public int getId_cliente() {
		return id_cliente;
	}

	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}

	public int getId_cuenta() {
		return id_cuenta;
	}

	public void setId_cuenta(int id_cuenta) {
		this.id_cuenta = id_cuenta;
	}

	public java.sql.Date getFechaSolicitud() {
		return fechaSolicitud;
	}

	public void setFechaSolicitud(java.sql.Date date) {
		this.fechaSolicitud = date;
	}

	public BigDecimal getImportePedido() {
		return importePedido;
	}

	public void setImportePedido(BigDecimal importePedido) {
		this.importePedido = importePedido;
	}

	public BigDecimal getImporteAPagar() {
		return importeAPagar;
	}

	public void setImporteAPagar(BigDecimal importeAPagar) {
		this.importeAPagar = importeAPagar;
	}

	public int getPlazoMeses() {
		return plazoMeses;
	}

	public void setPlazoMeses(int plazoMeses) {
		this.plazoMeses = plazoMeses;
	}

	public BigDecimal getMontoPorCuota() {
		return montoPorCuota;
	}

	public void setMontoPorCuota(BigDecimal montoPorCuota) {
		this.montoPorCuota = montoPorCuota;
	}

	public int getCantidadCuotas() {
		return cantidadCuotas;
	}

	public void setCantidadCuotas(int cantidadCuotas) {
		this.cantidadCuotas = cantidadCuotas;
	}

	public String getEstadoAutorizacion() {
		return estadoAutorizacion;
	}

	public void setEstadoAutorizacion(String estadoAutorizacion) {
		this.estadoAutorizacion = estadoAutorizacion;
	}

	public boolean isEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	@Override
	public String toString() {
		return "Prestamo [id_prestamo=" + id_prestamo + ", id_cliente=" + id_cliente + ", id_cuenta=" + id_cuenta
				+ ", fechaSolicitud=" + fechaSolicitud + ", importePedido=" + importePedido + ", importeAPagar="
				+ importeAPagar + ", plazoMeses=" + plazoMeses + ", montoPorCuota=" + montoPorCuota
				+ ", cantidadCuotas=" + cantidadCuotas + ", estadoAutorizacion=" + estadoAutorizacion + ", estado="
				+ estado + "]";
	}

	public int getCuotasPagadas() {
		return cuotasPagadas;
	}

	public void setCuotasPagadas(int cuotasPagadas) {
		this.cuotasPagadas = cuotasPagadas;
	}

    public boolean isPagable() {
        return this.isEstado()
            && "Aprobado".equals(this.getEstadoAutorizacion())
            && (this.getCantidadCuotas() > this.getCuotasPagadas());
    }

	public int CuotasRestantes() {
		int cr = getCantidadCuotas() - getCuotasPagadas();
		return cr;
	}
}