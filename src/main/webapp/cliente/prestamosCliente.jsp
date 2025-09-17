<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<div class="container mt-5">
	<div class="card shadow mb-4">
		<div class="card-header bg-primary text-white">
			<h4 class="mb-0">Solicitar Nuevo Préstamo</h4>
		</div>
		<div class="card-body">

			<form method="post" action="GestorPrestamoServlet">
				<input type="hidden" name="accion" value="solicitudPrestamo" />

				<div class="mb-3">
					<label for="cuentaDestino" class="form-label">Cuenta para
						recibir el préstamo</label> <select class="form-select" id="cuentaDestino"
						name="idCuentaDestino" required>
						<option value="">Seleccione una cuenta</option>
						<c:forEach var="cuenta" items="${listaCuentas}">
							<option value="${cuenta.id}">${cuenta.tipoCuenta} -
								${cuenta.numeroCuenta} (Saldo: $${cuenta.saldo})</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label for="importePedido" class="form-label">Monto
						Solicitado</label>
					<div class="input-group">
						<span class="input-group-text">$</span> <input type="number"
							class="form-control" id="importePedido" name="importePedido"
							step="100.00" min="100.00" required>
					</div>
					<div class="text">Monto mínimo: $100.00</div>
				</div>

				<div class="mb-3">
					<label for="meses" class="form-label">Plazo en Meses</label> <select
						class="form-select" id="meses" name="meses" required>
						<option value="">Seleccione un plazo</option>
						<option value="6">6 Meses-Interes del 25% mensual</option>
						<option value="12">12 Meses-Interes del 50% mensual</option>
						<option value="18">18 Meses-Interes del 100% mensual</option>
						<option value="24">24 Meses-Interes del 150% mensual</option>
						<option value="36">36 Meses-Interes del 200% mensual</option>
					</select>
					<div class="text">Elija el número de cuotas en meses.</div>
				</div>

				<div class="d-flex justify-content-end mt-4">
					<button type="submit" class="btn btn-primary me-2">
						<i ></i> Solicitar Préstamo
					</button>
					<a href="javascript:history.back()" class="btn btn-secondary">
						<i class="bi bi-x-circle"></i> Cancelar
					</a>
				</div>
			</form>
		</div>
	</div>
</div>
