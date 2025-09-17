<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<div class="row text-center">
	<div class="col-md-6">
		<div class="alert alert-success">
			<h4 class="alert-heading">Total de Ingresos</h4>
			<p class="display-6 fw-bold">
				<fmt:formatNumber value="${reporte.totalIngresos}" type="currency"
					currencySymbol="$ " />
			</p>
		</div>
	</div>
	<div class="col-md-6">
		<div class="alert alert-danger">
			<h4 class="alert-heading">Total de Egresos</h4>
			<p class="display-6 fw-bold">
				<fmt:formatNumber value="${reporte.totalEgresos}" type="currency"
					currencySymbol="$ " />
			</p>
		</div>
	</div>
</div>