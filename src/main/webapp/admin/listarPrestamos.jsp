<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet" />

<link rel="stylesheet"
	href="https://cdn.datatables.net/1.13.4/css/dataTables.bootstrap5.min.css" />

<div class="container mt-5">
	<h2 class="mb-4 text-primary">
		<i class="bi bi-cash-stack"></i> Lista de Prestamos
	</h2>
	<div class="card shadow bg-light rounded">
		<c:if test="${not empty mensajeError}">
			<div class="alert alert-danger" role="alert">${mensajeError}</div>
		</c:if>
		<c:if test="${not empty mensajeExito}">
			<div class="alert alert-danger" role="alert">${mensajeExito}</div>
		</c:if>
		<div class="card-body">
			<div class="table-responsive">
				<table class="table table-striped table-hover align-middle"
					id="tablaPrestamos">
					<thead class="table-dark">
						<tr>
							<th>ID Préstamo</th>
							<th>ID Cliente</th>
							<th>ID Cuenta</th>
							<th>Fecha Solicitud</th>
							<th>Importe Pedido</th>
							<th>Importe a Pagar</th>
							<th>Meses</th>
							<th>Monto Cuotas</th>
							<th>Cantidad Cuotas</th>
							<th>Estado Autorización</th>
							<th>Estado</th>
							<th>Acciones</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="prestamo" items="${listaPrestamos}">
							<tr>
								<td>${prestamo.id_prestamo}</td>
								<td>${prestamo.id_cliente}</td>
								<td>${prestamo.id_cuenta}</td>
								<td>${prestamo.fechaSolicitud}</td>
								<td>$${prestamo.importePedido}</td>
								<td>$${prestamo.importeAPagar}</td>
								<td>${prestamo.plazoMeses}</td>
								<td>$${prestamo.montoPorCuota}</td>
								<td>${prestamo.cantidadCuotas}</td>
								<td>${prestamo.estadoAutorizacion}</td>
								<td>${prestamo.estado ? 'Activo' : 'Inactivo'}</td>
								<td><a
									href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=detallePrestamo&id=${prestamo.id_prestamo}"
									class="btn btn-info btn-sm me-1"> <i class="bi bi-eye"></i>
										Detalle
								</a> <a
									href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=editarPrestamo&id=${prestamo.id_prestamo}"
									class="btn btn-warning btn-sm"> <i class="bi bi-pencil"></i>
										Editar
								</a></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
	</div>

</div>


<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script
	src="https://cdn.datatables.net/1.13.4/js/jquery.dataTables.min.js"></script>
<script
	src="https://cdn.datatables.net/1.13.4/js/dataTables.bootstrap5.min.js"></script>


<script>
	$(document).ready(function() {
		$('#tablaPrestamos').DataTable({
			language : {
				url : "//cdn.datatables.net/plug-ins/1.13.4/i18n/es-ES.json"
			},
			pagingType : "simple_numbers"
		});
	});
</script>
