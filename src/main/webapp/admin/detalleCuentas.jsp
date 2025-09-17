<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<div class="container mt-4">

	<div class="d-flex justify-content-between align-items-center mb-4">
		<h1 class="h2">Detalle de Cuenta (Panel de Administrador)</h1>
		<a
			href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=listarCuentas"
			class="btn btn-secondary">← Volver a la lista</a>
	</div>


	<div class="row">

		<div class="col-md-6 mb-4">

			<div class="card h-100">
				<div class="card-header fw-bold">
					<i class="bi bi-person-fill"></i> Información del Titular
				</div>
				<div class="card-body">
					<p class="card-text">
						<strong>Nombre:</strong> ${cliente.nombre} ${cliente.apellido}
					</p>
					<p class="card-text">
						<strong>DNI:</strong> ${cliente.dni}
					</p>
					<p class="card-text">
						<strong>CUIL:</strong> ${cliente.cuil}
					</p>
					<a
						href="${pageContext.request.contextPath}/GestorClienteServlet?accion=detalleCliente&id=${cliente.id}"
						class="btn btn-outline-primary btn-sm mt-2"> Ver Perfil
						Completo <i class="bi bi-arrow-right-circle"></i>
					</a>
				</div>
			</div>
		</div>


		<div class="col-md-6 mb-4">
			<div class="card h-100">
				<div class="card-header fw-bold">
					<i class="bi bi-wallet2"></i> Datos de la Cuenta
				</div>
				<div class="card-body">
					<p class="card-text">
						<strong>Tipo:</strong> ${cuenta.tipoCuenta.id}
					</p>
					<p class="card-text">
						<strong>N° Cuenta:</strong> ${cuenta.numeroCuenta}
					</p>
					<p class="card-text">
						<strong>CBU:</strong> ${cuenta.CBU}
					</p>
					<p class="card-text">
						<strong>Estado de cuenta:</strong>

						<c:choose>
							<c:when test="${cuenta.estado}">
								<span class="badge bg-success">ACTIVA</span>
							</c:when>
							<c:otherwise>
								<span class="badge bg-danger">BLOQUEADA / INACTIVA</span>
							</c:otherwise>
						</c:choose>
					</p>
				</div>
			</div>
		</div>
	</div>


	<div class="card mb-4">
		<div class="card-header fw-bold">
			<i class="bi bi-graph-up"></i> Estado Financiero y Movimientos
		</div>
		<div class="card-body">
			<div class="text-center mb-4">
				<h5 class="card-title text">Saldo Actual</h5>
				<p class="display-4 fw-bold text-primary">
					<fmt:formatNumber value="${cuenta.saldo}" type="currency"
						currencySymbol="$" />
				</p>
			</div>

			<h5 class="mb-3">Historial de Movimientos</h5>

			<div class="table-responsive">
				<table class="table table-striped table-hover">
					<thead class="table-light">
						<tr>
							<th>Fecha</th>
							<th>Detalle / Concepto</th>
							<th class="text-end">Importe</th>
						</tr>
					</thead>
					<tbody>
						<c:forEach var="mov" items="${movimientos}">
							<tr>
								<td><fmt:formatDate value="${mov.fecha}"
										pattern="dd/MM/yyyy HH:mm" /></td>
								<td>${mov.descripcion}</td>

								<td
									class="text-end fw-bold ${mov.monto > 0 ? 'text-success' : 'text-danger'}">
									<fmt:formatNumber value="${mov.monto}" type="currency"
										currencySymbol="$" />
								</td>
							</tr>
						</c:forEach>
						<c:if test="${empty movimientos}">
							<tr>
								<td colspan="3" class="text-center p-3">No hay movimientos
									registrados.</td>
							</tr>
						</c:if>
					</tbody>
				</table>
			</div>
		</div>
	</div>


	<div class="card">
		<div class="card-header fw-bold">
			<i class="bi bi-gear-fill"></i> Panel de Acciones
		</div>
		<div class="card-body d-flex flex-wrap gap-2">

			<form action="${pageContext.request.contextPath}/GestorCuentaServlet"
				method="post"
				onsubmit="return confirm('¿Confirma el cambio de estado de la cuenta?');">
				<input type="hidden" name="accion" value="cambiarEstadoCuenta">
				<input type="hidden" name="idCuenta" value="${cuenta.id}">
				<c:choose>
					<c:when test="${cuenta.estado}">
						<input type="hidden" name="action" value="bloquear">
						<button type="submit" class="btn btn-warning">
							<i class="bi bi-lock-fill"></i> Dar de Baja
						</button>
					</c:when>
					<c:otherwise>
						<input type="hidden" name="action" value="activar">
						<button type="submit" class="btn btn-success">
							<i class="bi bi-unlock-fill"></i> Activar
						</button>
					</c:otherwise>
				</c:choose>
			</form>
		</div>
	</div>
</div>
