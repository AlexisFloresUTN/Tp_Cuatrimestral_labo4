<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<div class="container mt-5">
	<div class="card shadow mb-4">
		<div class="card-header bg-primary text-white">
			<h4 class="mb-0">Detalle de la Cuenta
				#${cuentaDetalle.numeroCuenta}</h4>
		</div>
		<div class="card-body">
			<div class="row">
				<div class="col-md-6">
					<h5>Información General de la Cuenta</h5>
					<hr>
					<p>
						<strong>ID de Cuenta:</strong> ${cuentaDetalle.id}
					</p>
					<p>
						<strong>Número de Cuenta:</strong> ${cuentaDetalle.numeroCuenta}
					</p>
					<p>
						<strong>CBU:</strong> ${cuentaDetalle.CBU}
					</p>
					<p>
						<strong>Tipo de Cuenta:</strong> ${cuentaDetalle.tipoCuenta}
					</p>
					<p>
						<strong>Fecha de Creación:</strong> ${cuentaDetalle.fechaCreacion}
					</p>
				</div>
				<div class="col-md-6">
					<h5>Información del Saldo y Titular</h5>
					<hr>
					<h3 class="text-success mb-3">Saldo Actual:
						$${cuentaDetalle.saldo}</h3>

					<c:if test="${not empty cuentaDetalle.cliente}">
						<p>
							<strong>Titular:</strong> ${cuentaDetalle.cliente.nombre}
							${cuentaDetalle.cliente.apellido}
						</p>
						<p>
							<strong>DNI del Titular:</strong> ${cuentaDetalle.cliente.dni}
						</p>
						<p>
							<strong>Email del Titular:</strong> ${cuentaDetalle.cliente.mail}
						</p>
					</c:if>
					<c:if test="${empty cuentaDetalle.cliente}">
						<p class="text-muted">No se pudo cargar la información del
							titular.</p>
					</c:if>
				</div>
			</div>
			<c:if test="${not empty movimientosCuenta}">
				<h5 class="mt-4">Últimos Movimientos</h5>
				<hr>
				<div class="table-responsive">
					<table class="table table-striped table-sm">
						<thead>
							<tr>
								<th>Fecha</th>
								<th>Tipo</th>
								<th>Detalle</th>
								<th>Importe</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="mov" items="${movimientosCuenta}">
								<tr>
									<td>${mov.fecha}</td>
									<td>${mov.tipoMovimiento.descripcion}</td>
									<td>${mov.descripcion}</td>
									<td>$${mov.monto}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</c:if>
			<c:if test="${empty movimientosCuenta}">
				<div class="alert alert-info mt-4" role="alert">No hay
					movimientos recientes para esta cuenta.</div>
			</c:if>

			<div class="d-flex justify-content-end mt-4">
				<div class="mt-4">
					<button onclick="history.back()" class="btn btn-secondary">Volver</button>
				</div>
			</div>
		</div>
	</div>
</div>