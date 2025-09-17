<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<style>
.transfer-card {
	background-color: #f8f9fa;
	border: 1px solid #e9ecef;
}

.form-label {
	font-weight: 500;
	color: #495057;
}

.saldo-en-opcion {
	font-size: 0.85em;
	color: #6c757d;
	margin-left: 10px;
}
</style>

<div class="container mt-4 mb-5">
	<div class="card shadow-lg border-0">
		<div class="card-body p-lg-5">
			<div class="text-center mb-5">
				<i class="bi bi-send-check-fill display-3 text-primary"></i>
				<h2 class="h2 mt-2">Transfiere Dinero de Forma Segura</h2>
				<p class="text-muted">Completa los siguientes pasos para
					realizar tu transferencia.</p>
			</div>
			<c:if test="${not empty error}">
				<div class="alert alert-danger d-flex align-items-center"
					role="alert">
					<i class="bi bi-exclamation-triangle-fill me-2"></i>
					<div>${error}</div>
				</div>
			</c:if>
			<form method="post"
				action="${pageContext.request.contextPath}/GestorTransferenciaServlet">
				<input type="hidden" name="accion" value="verificar" />
				<div class="row g-4 mb-4">
					<div class="col-md-6">
						<div class="card h-100 transfer-card">
							<div class="card-body">
								<h5 class="card-title mb-3 text-dark">
									<span class="badge bg-primary me-2">1</span>Desde
								</h5>
								<label for="cuentaOrigen" class="form-label">Elige tu
									cuenta de origen:</label> <select class="form-select form-select-lg"
									id="cuentaOrigen" name="idCuentaOrigen" required>
									<option value="" disabled ${emptyparam.idCuentaOrigen ? 'selected' : ''}>--
										Seleccionar cuenta --</option>
									<c:forEach var="cuenta" items="${cuentasDelCliente}">
										<option value="${cuenta.id}"
											${cuenta.id == param.idCuentaOrigen ? 'selected' : ''}>
											${cuenta.tipoCuenta.descripcion} |
											...${cuenta.numeroCuenta.substring(cuenta.numeroCuenta.length() - 4)}
											(Saldo:
											<fmt:formatNumber value="${cuenta.saldo}" type="currency"
												currencySymbol="$ " />)
										</option>
									</c:forEach>
								</select>
								<div class="form-text mt-2">El saldo de cada cuenta se
									muestra en el menú desplegable.</div>
							</div>
						</div>
					</div>
					<div class="col-md-6">
						<div class="card h-100 transfer-card">
							<div class="card-body">
								<h5 class="card-title mb-3 text-dark">
									<span class="badge bg-primary me-2">2</span>Para
								</h5>
								<label for="cbuCuentaDestino" class="form-label">Ingresa
									el CBU de destino:</label> <input type="text"
									class="form-control form-control-lg" id="cbuCuentaDestino"
									name="cbuCuentaDestino" placeholder="22 dígitos numéricos"
									required pattern="\d{22}"
									title="El CBU debe contener 22 dígitos"
									value="${param.cbuCuentaDestino}">
							</div>
						</div>
					</div>
				</div>
				<div class="card transfer-card mb-4">
					<div class="card-body">
						<h5 class="card-title mb-3 text-dark">
							<span class="badge bg-primary me-2">3</span>Monto y Concepto
						</h5>
						<div class="row">
							<div class="col-md-6 mb-3 mb-md-0">
								<label for="monto" class="form-label">¿Cuánto quieres
									transferir?</label>
								<div class="input-group input-group-lg">
									<span class="input-group-text">$</span> <input type="number"
										class="form-control" id="monto" name="monto" step="0.01"
										min="0.01" required value="${param.monto}" placeholder="0.00">
								</div>
							</div>
							<div class="col-md-6">
								<label for="concepto" class="form-label">Concepto
									(Opcional)</label> <input type="text" class="form-control"
									id="concepto" name="concepto" value="${param.concepto}"
									placeholder="Ej: Pago alquiler">
							</div>
						</div>
					</div>
				</div>
				<div class="d-grid mt-4">
					<button type="submit" class="btn btn-primary btn-lg">
						<i class="bi bi-arrow-right-circle me-2"></i>Continuar a la
						Verificación
					</button>
				</div>
			</form>
		</div>
	</div>
</div>