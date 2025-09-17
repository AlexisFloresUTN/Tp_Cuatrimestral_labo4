<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Listado de Cuentas</title>


<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
<link rel="stylesheet"
	href="https://cdn.datatables.net/2.0.7/css/dataTables.bootstrap5.css">
</head>
<body>

	<div class="container mt-4 mb-5">


		<div
			class="d-flex justify-content-between align-items-center mb-4 flex-wrap">
			<h2 class="h2 text-primary">
				<i class="bi bi-wallet2"></i> Gestión de Cuentas Bancarias
			</h2>
			<a
				href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=nuevaCuenta"
				class="btn btn-success"> <i class="bi bi-plus-circle-fill"></i>
				Nueva Cuenta
			</a>
		</div>




		<div class="card shadow-sm">
			<div class="card-body">
				<div class="table-responsive">

					<table id="tablaCuentas"
						class="table table-striped table-hover align-middle"
						style="width: 100%">
						<thead>
							<tr>
								<th>ID</th>
								<th>N° de Cuenta</th>
								<th>CBU</th>
								<th>Tipo</th>
								<th>Cliente</th>
								<th class="text-end">Saldo</th>
								<th class="text-center">Estado</th>
								<th class="text-center no-sort">Acciones</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="cuenta" items="${listaCuentas}">
								<tr>
									<td>${cuenta.id}</td>
									<td>${cuenta.numeroCuenta}</td>
									<td>${cuenta.CBU}</td>
									<td>${cuenta.tipoCuenta.descripcion}</td>
									<td>${cuenta.cliente.nombre}${cuenta.cliente.apellido}</td>
									<td class="text-end fw-bold"><fmt:formatNumber
											value="${cuenta.saldo}" type="currency" currencySymbol="$ " />
									</td>
									<td class="text-center"><c:choose>
											<c:when test="${cuenta.estado}">
												<span class="badge bg-success">Activa</span>
											</c:when>
											<c:otherwise>
												<span class="badge bg-danger">Inactiva</span>
											</c:otherwise>
										</c:choose></td>
									<td class="text-center"><a
										href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=detalleCuenta&id=${cuenta.id}&idCliente=${cuenta.cliente.id}"
										class="btn btn-info btn-sm" title="Ver Detalle"> <i
											class="bi bi-eye"></i>
									</a></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div>


	<script src="https://code.jquery.com/jquery-3.7.1.js"></script>
	<script src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>
	<script
		src="https://cdn.datatables.net/2.0.7/js/dataTables.bootstrap5.js"></script>


	<script>
		$(document)
				.ready(
						function() {
							$('#tablaCuentas')
									.DataTable(
											{
												language : {
													"sProcessing" : "Procesando...",
													"sLengthMenu" : "Mostrar _MENU_ registros",
													"sZeroRecords" : "No se encontraron resultados",
													"sEmptyTable" : "Ningún dato disponible en esta tabla",
													"sInfo" : "Mostrando registros del _START_ al _END_ de un total de _TOTAL_ registros",
													"sInfoEmpty" : "Mostrando registros del 0 al 0 de un total de 0 registros",
													"sInfoFiltered" : "(filtrado de un total de _MAX_ registros)",
													"sInfoPostFix" : "",
													"sSearch" : "Buscar:",

													"sInfoThousands" : ",",
													"sLoadingRecords" : "Cargando...",
													"oPaginate" : {
														"sFirst" : "Primero",
														"sLast" : "Último",
														"sNext" : "Siguiente",
														"sPrevious" : "Anterior"
													},
													"oAria" : {
														"sSortAscending" : ": Activar para ordenar la columna de manera ascendente",
														"sSortDescending" : ": Activar para ordenar la columna de manera descendente"
													}
												},

											});
						});
	</script>

</body>
</html>
