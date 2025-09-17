<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Listado de Clientes</title>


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
				<i class="bi bi-people-fill me-2"></i>Gestión de Clientes
			</h2>
			<a
				href="${pageContext.request.contextPath}/GestorClienteServlet?accion=nuevoCliente"
				class="btn btn-success"> <i class="bi bi-person-plus-fill me-2"></i>Nuevo
				Cliente
			</a>
		</div>
		<div class="card shadow-sm">
			<div class="card-header bg-light">
				<h5 class="mb-0">Clientes Registrados</h5>
			</div>
			<div class="card-body">
				<div class="table-responsive">

					<table id="tablaClientes"
						class="table table-striped table-hover align-middle"
						style="width: 100%">
						<thead class="table-dark">
							<tr>
								<th>ID</th>
								<th>DNI</th>
								<th>Nombre</th>
								<th>Apellido</th>
								<th>Estado</th>
								<th class="text-center no-sort">Acciones</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="cliente" items="${listaClientes}">
								<tr>
									<td><span class="badge bg-secondary">${cliente.id}</span></td>
									<td>${cliente.dni}</td>
									<td>${cliente.nombre}</td>
									<td>${cliente.apellido}</td>
									<td><c:choose>
											<c:when test="${cliente.estado}">
												<span class="badge bg-success">Activo</span>
											</c:when>
											<c:otherwise>
												<span class="badge bg-danger">Inactivo</span>
											</c:otherwise>
										</c:choose></td>
									<td class="text-center"><a
										href="${pageContext.request.contextPath}/GestorClienteServlet?accion=detalleCliente&id=${cliente.id}"
										class="btn btn-info btn-sm" title="Ver Detalle"> <i
											class="bi bi-eye-fill"></i>
									</a> <a
										href="${pageContext.request.contextPath}/GestorClienteServlet?accion=editarCliente&id=${cliente.id}"
										class="btn btn-warning btn-sm" title="Editar Cliente"> <i
											class="bi bi-pencil-fill"></i>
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
							$('#tablaClientes')
									.DataTable(
											{

												"language" : {
													"url" : "https://cdn.datatables.net/plug-ins/2.0.7/i18n/es-ES.json"
												},

												"lengthMenu" : [
														[ 10, 25, 50, -1 ],
														[ 10, 25, 50, "Todos" ] ],
												"pageLength" : 10,

												"columnDefs" : [ {
													"orderable" : false,
													"targets" : 'no-sort'
												}

												]
											});
						});
	</script>

</body>
</html>