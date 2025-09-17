<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Detalle de Prestamo - Admin</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

</head>

<div class="container mt-4 mb-5">


	<div class="d-flex justify-content-between align-items-center mb-4">
		<h1 class="h2">Detalle de Prestamo #${prestamo.id_prestamo}</h1>
		<a href="GestorCuentaServlet?accion=listarPrestamos"
			class="btn btn-secondary">Volver a la lista de Prestamos</a>
	</div>


	<c:if test="${prestamo.estadoAutorizacion == 'Pendiente'}">
		<div class="card border-warning mb-4 shadow-sm">
			<div class="card-header bg-warning text-dark fw-bold">
				<i class="bi bi-exclamation-triangle-fill"></i> Prestamo Pendiente
				de Autorizacion
			</div>
			<div class="card-body text-center">
				<p class="lead">Este prestamo esta pendiente de revision. Por
					favor, apruebe o rechace la solicitud.</p>
				<div class="d-flex justify-content-center gap-3 mt-3">




					<form action="GestorPrestamoServlet" method="POST"
						onsubmit="return confirm('Â¿Esta seguro de que desea APROBAR este prestamo? Esta accion depositara el dinero en la cuenta del cliente.');">
						<input type="hidden" name="accion" value="aprobarPrestamo">
						<input type="hidden" name="idPrestamo"
							value="${prestamo.id_prestamo}">
						<button type="submit" class="btn btn-success btn-lg">
							<i class="bi bi-check-circle-fill"></i> Aprobar
						</button>
					</form>



					<form action="GestorPrestamoServlet" method="POST"
						onsubmit="return confirm('Â¿Esta seguro de que desea RECHAZAR este prestamo?');">
						<input type="hidden" name="accion" value="rechazarPrestamo">
						<input type="hidden" name="idPrestamo"
							value="${prestamo.id_prestamo}">
						<button type="submit" class="btn btn-danger btn-lg">
							<i class="bi bi-x-circle-fill"></i> Rechazar
						</button>
					</form>
				</div>
			</div>
		</div>
	</c:if>


	<c:if test="${prestamo.estadoAutorizacion == 'Aprobado'}">
		<div class="alert alert-success fw-bold">
			<i class="bi bi-check-all"></i> Este prestamo fue APROBADO.
		</div>
	</c:if>
	<c:if test="${prestamo.estadoAutorizacion == 'Rechazado'}">
		<div class="alert alert-danger fw-bold">
			<i class="bi bi-x-octagon-fill"></i> Este prestamo fue RECHAZADO.
		</div>
	</c:if>




	<div class="row">

		<div class="col-lg-7 mb-4">
			<div class="card h-100">
				<div class="card-header  fw-bold">
					<i class="bi bi-file-earmark-text-fill"></i> Resumen del Prestamo
				</div>
				<div class="card-body">
					<div class="row">
						<div class="col-sm-6">
							<p>
								<strong>Importe Solicitado:</strong>
							</p>
							<p class="h4 text-primary">
								<fmt:formatNumber value="${prestamo.importePedido}"
									type="currency" currencySymbol="$ " />
							</p>
						</div>
						<div class="col-sm-6">
							<p>
								<strong>Total a Devolver:</strong>
							</p>
							<p class="h4">
								<fmt:formatNumber value="${prestamo.importeAPagar}"
									type="currency" currencySymbol="$ " />
							</p>
						</div>
					</div>
					<hr>
					<p>
						<strong>Plazo de Pago:</strong> ${prestamo.plazoMeses} meses
					</p>
					<p>
						<strong>Monto por Cuota:</strong>
						<fmt:formatNumber value="${prestamo.montoPorCuota}"
							type="currency" currencySymbol="$ " />
					</p>
					<p>
						<strong>Fecha de Solicitud:</strong>
						<fmt:formatDate value="${prestamo.fechaSolicitud}"
							pattern="dd/MM/yyyy HH:mm" />
					</p>
					<p>
						<strong>Cuenta Destino (Deposito):</strong> Num -
						${prestamo.id_cuenta}
					</p>
				</div>
			</div>
		</div>



		<div class="col-lg-5 mb-4">
			<div class="card h-100">
				<div class="card-header  fw-bold">
					<i class="bi bi-person-fill"></i> Solicitado por
				</div>
				<div class="card-body">
					<p>
						<strong>Cliente:</strong> ${cliente.nombre} ${cliente.apellido}
					</p>
					<p>
						<strong>DNI:</strong> ${cliente.dni}
					</p>
					<p>
						<strong>CUIL:</strong> ${cliente.cuil}
					</p>
					<p>
						<strong>Correo:</strong> ${cliente.mail}
					</p>
					<a
						href="${pageContext.request.contextPath}/GestorClienteServlet?accion=detalleCliente&id=${cliente.id}"
						class="btn btn-outline-primary btn-sm mt-2"> Ver Perfil
						Completo del Cliente <i class="bi bi-arrow-right-circle"></i>
					</a>
				</div>
			</div>
		</div>
	</div>




	<div class="card">
		<div class="card-header  fw-bold">
			<i class="bi bi-calendar-check-fill"></i> Plan de Pagos y Estado de
			Cuotas
		</div>
		<div class="card-body p-0">
			<div class="table-responsive">
				<table class="table table-striped table-hover mb-0 align-middle">
					<thead class="table-light">
						<tr>
							<th class="text-center"># Cuota</th>
							<th>Monto</th>
							<th class="text-center">Estado</th>
							<th>Fecha de Pago</th>
						</tr>
					</thead>
					<tbody>
						<c:if test="${empty listaCuotas}">
							<tr>
								<td colspan="5" class="text-center p-4">Las cuotas se
									generaran al aprobar el prestamo.</td>
							</tr>
						</c:if>
						<c:forEach var="cuotas" items="${listaCuotas}">

							<tr class="${cuotas.estadoPago}">
								<td class="text-center fw-bold">${cuotas.numeroCuota}</td>
								<td><fmt:formatNumber value="${cuotas.montoCuota}"
										type="currency" currencySymbol="$ " /></td>
								<td class="text-center"><c:if test="${cuotas.estadoPago}">
										<span class="badge bg-success">Pagada</span>
									</c:if> <c:if test="${not cuotas.estadoPago}">
										<span class="badge bg-secondary">Pendiente</span>
									</c:if></td>
								<td><c:if test="${not empty cuotas.fechaPago}">
										<fmt:formatDate value="${cuotas.fechaPago}"
											pattern="dd/MM/yyyy" />
									</c:if> <c:if test="${empty cuotas.fechaPago}">
                                        --
                                    </c:if></td>
							</tr>
						</c:forEach>
					</tbody>
				</table>
			</div>
		</div>
	</div>

</div>