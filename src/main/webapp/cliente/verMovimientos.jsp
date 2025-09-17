<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<div class="container mt-4">
	<h3 class="text-primary mb-4">
		<i class="bi bi-clock-history"></i> Historial de Movimientos
	</h3>

	<div class="table-responsive">
		<table class="table table-striped table-bordered align-middle">
			<thead class="table-dark">
				<tr>
					<th>Fecha</th>
					<th>Cuenta (CBU)</th>
					<th>Tipo</th>
					<th>Detalle</th>
					<th class="text-end">Importe</th>
				</tr>
			</thead>
			<tbody>
				<c:if test="${empty listaMovimientos}">
					<tr>
						<td colspan="5" class="text-center text-muted">No hay
							movimientos para mostrar.</td>
					</tr>
				</c:if>

				<c:forEach var="movimiento" items="${listaMovimientos}">
					<tr>
						<td><fmt:formatDate value="${movimiento.fecha}"
								pattern="dd/MM/yyyy HH:mm:ss" /></td>
						<td>${movimiento.CBU}</td>
						<td>${movimiento.tipoMovimiento.descripcion}</td>
						<td>${movimiento.descripcion}</td>
						<td class="text-end"><fmt:formatNumber
								value="${movimiento.monto}" type="currency" currencySymbol="$ " />
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</div>