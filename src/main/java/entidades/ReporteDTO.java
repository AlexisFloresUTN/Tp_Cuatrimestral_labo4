package entidades;


import java.math.BigDecimal;

public class ReporteDTO {
    private BigDecimal totalIngresos;
    private BigDecimal totalEgresos;

    public BigDecimal getTotalIngresos() {
		return totalIngresos;
	}
	public void setTotalIngresos(BigDecimal totalIngresos) {
		this.totalIngresos = totalIngresos;
	}
	public BigDecimal getTotalEgresos() {
		return totalEgresos;
	}
	public void setTotalEgresos(BigDecimal totalEgresos) {
		this.totalEgresos = totalEgresos;
	}

}
