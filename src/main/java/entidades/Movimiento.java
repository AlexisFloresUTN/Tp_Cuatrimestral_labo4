package entidades;

import java.math.BigDecimal;
import java.util.Date;

public class Movimiento {
	private int id;
	private String CBU;
	private int idCuenta;
	private Date fecha;
	private TipoMovimiento tipoMovimiento;
	private BigDecimal monto;
	private String descripcion;


	public Movimiento(int id, String cBU, int idCuenta, Date fecha, TipoMovimiento tipoMovimiento, BigDecimal monto,
			String descripcion) {
		super();
		this.id = id;
		CBU = cBU;
		this.idCuenta = idCuenta;
		this.fecha = fecha;
		this.tipoMovimiento = tipoMovimiento;
		this.monto = monto;
		this.descripcion = descripcion;
	}

	public int getId() {
		return id;
	}
	public void setId(int movimientoId) {
		this.id = movimientoId;
	}
	public Movimiento() {
		super();
	}

	public int getIdCuenta() {
		return idCuenta;
	}
	public void setIdCuenta(int cuentaId) {
		this.idCuenta = cuentaId;
	}
	public String getCBU() {
        return CBU;
    }
    public void setCBU(String CBU) {
        this.CBU = CBU;
    }
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public TipoMovimiento getIdTipoMovimiento() {
		return tipoMovimiento;
	}
	public void setTipoMovimiento(TipoMovimiento tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}
	public TipoMovimiento getTipoMovimiento() {
		return tipoMovimiento;
	}

	public BigDecimal getMonto() {
		return monto;
	}
	public void setMonto(BigDecimal bigDecimal) {
		this.monto = bigDecimal;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
}
