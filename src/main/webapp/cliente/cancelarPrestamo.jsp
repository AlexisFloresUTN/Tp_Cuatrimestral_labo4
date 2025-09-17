<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<div class="container mt-5">
	<div class="row justify-content-center">
		<div class="col-md-8">
			<div class="card shadow">
				<div class="card-header bg-danger text-white">
					<h4 class="mb-0">Cancelar Préstamo por Completo</h4>
				</div>
				<div class="card-body">
					<c:if test="${saldoPendiente > 0}">
						<h5 class="card-title">Resumen de la Cancelación</h5>
						<p>Estás a punto de pagar el saldo total restante de tu
							préstamo. Esta acción es irreversible.</p>
						<ul class="list-group list-group-flush mb-4">
							<li
								class="list-group-item d-flex justify-content-between align-items-center">
								Préstamo N°: <strong>${prestamo.id_prestamo}</strong>
							</li>
							<li
								class="list-group-item d-flex justify-content-between align-items-center">
								Cuotas Pendientes: <strong>${prestamo.cantidadCuotas - prestamo.cuotasPagadas}</strong>
							</li>
							<li
								class="list-group-item d-flex justify-content-between align-items-center">
								Monto Total a Pagar: <strong class="text-danger fs-4">
									<fmt:formatNumber value="${saldoPendiente}" type="currency"
										currencySymbol="$ " />
							</strong>
							</li>
						</ul>

						<form method="post"
							action="${pageContext.request.contextPath}/GestorPrestamoServlet">
							<input type="hidden" name="accion"
								value="confirmarCancelacionTotal" /> <input type="hidden"
								name="idPrestamo" value="${prestamo.id_prestamo}" /> <input
								type="hidden" name="montoTotal" value="${saldoPendiente}" />

							<div class="mb-3">
								<label for="cuentaDebito" class="form-label fw-bold">Selecciona
									la cuenta para el débito:</label> <select
									class="form-select form-select-lg" id="cuentaDebito"
									name="idCuentaDebito" required>
									<option value="">-- Mis Cuentas --</option>
									<c:forEach var="cuenta" items="${cuentasDelCliente}">
										<c:if test="${cuenta.saldo >= saldoPendiente}">
											<option value="${cuenta.id}">
												${cuenta.tipoCuenta.descripcion} |
												...${cuenta.numeroCuenta.substring(cuenta.numeroCuenta.length() - 4)}
												(Saldo:
												<fmt:formatNumber value="${cuenta.saldo}" type="currency"
													currencySymbol="$" />)
											</option>
										</c:if>
									</c:forEach>
								</select>
								<div class="form-text">Solo se muestran las cuentas con
									saldo suficiente para cancelar el préstamo.</div>
							</div>

							<div class="d-flex justify-content-end mt-4">
								<button type="submit" class="btn btn-danger me-2">
									<i class="bi bi-exclamation-triangle"></i> Confirmar
									Cancelación
								</button>
								<a href="javascript:history.back()" class="btn btn-secondary">
									<i class="bi bi-x-circle"></i> Volver
								</a>
							</div>
						</form>
					</c:if>
					<c:if test="${saldoPendiente <= 0}">
						<div class="alert alert-success text-center" role="alert">
							¡Este préstamo ya ha sido pagado en su totalidad!</div>
						<div class="d-flex justify-content-end mt-4">
							<a href="javascript:history.back()" class="btn btn-secondary">
								Volver </a>
						</div>
					</c:if>

				</div>
			</div>
		</div>
	</div>
</div>