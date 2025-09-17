<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<div class="container mt-5">
	<div class="card shadow mb-4">
		<div class="card-header bg-primary text-white">
			<h4 class="mb-0">Mis Cuentas</h4>
		</div>
		<div class="card-body">
			<p class="text">Aquí puedes visualizar un resumen de tus cuentas
				y su saldo actual.</p>
		</div>
	</div>

	<div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
		<c:choose>
			<c:when test="${not empty cuentasDelCliente}">
				<c:forEach var="cuenta" items="${cuentasDelCliente}">
					<div class="col">
						<div class="card h-100 shadow-sm">
							<div class="card-header bg-primary text-white">
								<h5 class="mb-0">${cuenta.tipoCuenta}</h5>
							</div>
							<div class="card-body">
								<p class="card-text">
									<strong>Número de Cuenta:</strong> ${cuenta.numeroCuenta}
								</p>
								<p class="card-text">
									<strong>CBU:</strong> ${cuenta.CBU}
								</p>
								<h3 class="card-title text-success mb-3">Saldo:
									$${cuenta.saldo}</h3>
								<a
									href="GestorCuentaServlet?accion=detalleCuenta&id=${cuenta.id}"
									class="btn btn-info mt-2"> <i class="bi bi-info-circle"></i>
									Ver Detalle
								</a>
							</div>
							<div class="card-footer text">Creada el:
								${cuenta.fechaCreacion}</div>
						</div>
					</div>
				</c:forEach>
			</c:when>
			<c:otherwise>
				<div class="col-12">
					<div class="alert alert-info text-center" role="alert">No
						tienes cuentas asociadas en este momento.</div>
				</div>
			</c:otherwise>
		</c:choose>
	</div>
</div>