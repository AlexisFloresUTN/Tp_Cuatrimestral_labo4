<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<div class="container mt-5">
	<div class="row justify-content-center">
		<div class="col-md-8">
			<div class="card shadow">
				<div class="card-header bg-primary text-white">
					<h4 class="mb-0">Confirmar Pago de Préstamo</h4>
				</div>
				<div class="card-body">

					<c:if test="${not empty proximaCuota && prestamo.pagable}">
						<h5 class="card-title">Detalles del Pago</h5>
						<p>Estás a punto de pagar la siguiente cuota de tu préstamo.</p>
						<ul class="list-group list-group-flush mb-4">
							<li
								class="list-group-item d-flex justify-content-between align-items-center">
								Préstamo N°: <strong>${prestamo.id_prestamo}</strong>
							</li>
							<li
								class="list-group-item d-flex justify-content-between align-items-center">
								Cuota a Pagar: <strong>${proximaCuota.numeroCuota} de
									${prestamo.cantidadCuotas}</strong>
							</li>
							<li
								class="list-group-item d-flex justify-content-between align-items-center">
								Monto de la Cuota: <strong class="text-success fs-5"> <fmt:formatNumber
										value="${proximaCuota.montoCuota}" type="currency"
										currencySymbol="$ " />
							</strong>
							</li>
						</ul>
						<form method="post"
							action="${pageContext.request.contextPath}/GestorPrestamoServlet">
							<input type="hidden" name="accion" value="confirmarPagoCuota" />
							<input type="hidden" name="idPrestamo"
								value="${prestamo.id_prestamo}" /> <input type="hidden"
								name="idCuota" value="${proximaCuota.idCuota}" /> <input
								type="hidden" name="monto" value="${proximaCuota.montoCuota}" />

							<div class="mb-3">
								<label for="cuentaDebito" class="form-label fw-bold">Selecciona
									la cuenta para el débito:</label> <select
									class="form-select form-select-lg" id="cuentaDebito"
									name="idCuentaDebito" required>
									<option value="">-- Mis Cuentas --</option>
									<c:forEach var="cuenta" items="${cuentasDelCliente}">
										<c:if test="${cuenta.saldo >= proximaCuota.montoCuota}">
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
									saldo suficiente para cubrir la cuota.</div>
							</div>

							<div class="d-flex justify-content-end mt-4">
								<button type="submit" class="btn btn-success me-2">
									<i class="bi bi-check-circle"></i> Confirmar Pago
								</button>
								<a href="javascript:history.back()" class="btn btn-secondary">
									<i class="bi bi-x-circle"></i> Cancelar
								</a>
							</div>
						</form>
					</c:if>
					<c:if test="${empty proximaCuota}">
						<div class="alert alert-info text-center" role="alert">
							¡Felicidades! No tienes cuotas pendientes de pago para este
							préstamo.</div>
						<div class="d-flex justify-content-end mt-4">
							<a href="javascript:history.back()" class="btn btn-secondary">
								Volver </a>
						</div>
					</c:if>
					<c:if test="${!prestamo.pagable}">
						<div class="alert alert-info text-center" role="alert">
							PRESTAMO NO APROBADO.</div>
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