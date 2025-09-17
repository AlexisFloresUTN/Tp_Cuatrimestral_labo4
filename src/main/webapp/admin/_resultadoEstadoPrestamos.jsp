<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<div class="table-responsive">
	<table class="table table-bordered table-hover align-middle">
		<thead class="table-light">
			<tr>
				<th>Estado de Autorización</th>
				<th class="text-center">Cantidad de Préstamos</th>
				<th class="text-end">Monto Total Solicitado</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="item" items="${listaResultados}">
				<tr>
					<td><span class="badge bg-secondary">${item.estadoAutorizacion}</span></td>
					<td class="text-center">${item.cantidad}</td>
					<td class="text-end fw-bold"><fmt:formatNumber
							value="${item.montoTotal}" type="currency" currencySymbol="$ " /></td>
				</tr>
			</c:forEach>
			<c:if test="${empty listaResultados}">
				<tr>
					<td colspan="3" class="text-center text-muted">No se
						encontraron préstamos en el período seleccionado.</td>
				</tr>
			</c:if>
		</tbody>
	</table>
</div>