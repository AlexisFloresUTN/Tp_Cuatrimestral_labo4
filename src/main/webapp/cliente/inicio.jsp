
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<c:if test="${param.msg == 'transferencia_ok'}">
	<div class="alert alert-success" role="alert">¡Transferencia
		realizada con éxito!</div>
</c:if>

<div class="row">
	<div class="col-12">
		<h3 class="h4 mb-3">Resumen de tus Cuentas</h3>
	</div>

	<c:if test="${empty listaCuentas}">
		<div class="col-12">
			<div class="alert alert-info">Aún no tienes cuentas asignadas.</div>
		</div>
	</c:if>

	<c:forEach var="cuenta" items="${listaCuentas}">
		<div class="col-md-6 col-lg-4 mb-4">
			<div class="card shadow-sm h-100">
				<div class="card-body d-flex flex-column">
					<h5 class="card-title">
						<i class="bi bi-wallet2 text-primary"></i>
						${cuenta.tipoCuenta.descripcion}
					</h5>
					<p class="card-text text-muted">N°
						...${cuenta.numeroCuenta.substring(cuenta.numeroCuenta.length() - 4)}</p>
					<div class="mt-auto">
						<p class="mb-2">Saldo Disponible:</p>
						<p class="h3 fw-bold">
							<fmt:formatNumber value="${cuenta.saldo}" type="currency"
								currencySymbol="$ " />
						</p>
						<a
							href="${pageContext.request.contextPath}/GestorClienteServlet?accion=listarMovimientosPorCliente"
							class="btn btn-outline-primary mt-2"> Ver Movimientos </a>
					</div>
				</div>
			</div>
		</div>
	</c:forEach>
</div>

<hr class="my-4">

<div class="row text-center">
	<div class="col-12">
		<h3 class="h4 mb-4">Acciones Rápidas</h3>
	</div>
	<div class="col-md-4 mb-3">
		<div class="card h-100">
			<div class="card-body">
				<i class="bi bi-send-fill display-4 text-success"></i>
				<h5 class="card-title mt-3">Transferir Dinero</h5>
				<p class="card-text">Envía dinero a tus cuentas o a las de otros
					clientes.</p>
				<a
					href="${pageContext.request.contextPath}/GestorTransferenciaServlet?accion=iniciar"
					class="btn btn-success">Iniciar Transferencia</a>
			</div>
		</div>
	</div>
	<div class="col-md-4 mb-3">
		<div class="card h-100">
			<div class="card-body">
				<i class="bi bi-receipt-cutoff display-4 text-warning"></i>
				<h5 class="card-title mt-3">Pagar Préstamos</h5>
				<p class="card-text">Consulta tus cuotas y realiza pagos.</p>
				<a
					href="${pageContext.request.contextPath}/GestorPrestamoServlet?accion=listarPrestamosDeCliente"
					class="btn btn-warning position-relative"> Ver mis Préstamos <c:if
						test="${prestamosPendientes > 0}">
						<span
							class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
							${prestamosPendientes} <span class="visually-hidden">cuotas
								pendientes</span>
						</span>
					</c:if>
				</a>
			</div>
		</div>
	</div>
	<div class="col-md-4 mb-3">
		<div class="card h-100">
			<div class="card-body">
				<i class="bi bi-cash-coin display-4 text-info"></i>
				<h5 class="card-title mt-3">Solicitar Préstamo</h5>
				<p class="card-text">Pide un préstamo al banco de forma
					sencilla.</p>
				<a
					href="${pageContext.request.contextPath}/GestorPrestamoServlet?accion=formulariopedirPrestamo"
					class="btn btn-info">Nueva Solicitud</a>
			</div>
		</div>
	</div>
</div>

<hr class="my-4">

<div class="row">
	<div class="col-12">
		<h3 class="h4 mb-3">Últimos Movimientos</h3>
		<div class="table-responsive">
			<table class="table table-hover">
				<thead>
					<tr>
						<th>Fecha</th>
						<th>Detalle</th>
						<th>Cuenta</th>
						<th class="text-end">Importe</th>
					</tr>
				</thead>
				<tbody>
					<c:if test="${empty movimientos}">
						<tr>
							<td colspan="4" class="text-center p-3">No tienes
								movimientos recientes.</td>
						</tr>
					</c:if>
					<c:forEach var="mov" items="${movimientos}">
						<tr>
							<td><fmt:formatDate value="${mov.fecha}"
									pattern="dd/MM HH:mm" /></td>
							<td>${mov.descripcion}</td>
							<td>${mov.idCuenta}</td>
							<td
								class="text-end fw-bold ${mov.monto > 0 ? 'text-success' : 'text-danger'}">
								<fmt:formatNumber value="${mov.monto}" type="currency"
									currencySymbol="$ " />
							</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>
</div>