<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<div class="container mt-5">
	<div class="card shadow mb-4">
		<div class="card-header bg-primary text-white">
			<h4 class="mb-0">Mis Préstamos Solicitados</h4>
		</div>
		<div class="card-body">
			<p class="text">Aquí puedes ver el estado y los detalles de tus
				préstamos.</p>
		</div>
	</div>

	<div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
		<c:choose>
			<c:when test="${not empty listaMisPrestamos}">
				<c:forEach var="prestamo" items="${listaMisPrestamos}">
					<div class="col">
						<div class="card h-100 shadow-sm">
							<div class="card-header bg-dark text-white">
								<h5 class="mb-0">Préstamo #${prestamo.id_prestamo}</h5>
							</div>
							<div class="card-body">
								<p class="card-text">
									<strong>Monto Solicitado:</strong> $
									<fmt:formatNumber value="${prestamo.importePedido}"
										type="number" minFractionDigits="2" maxFractionDigits="2" />
								</p>
								<p class="card-text">
									<strong>Importe a Pagar:</strong> $
									<fmt:formatNumber value="${prestamo.importeAPagar}"
										type="number" minFractionDigits="2" maxFractionDigits="2" />
								</p>
								<p class="card-text">
									<strong>Cuota Mensual:</strong> $
									<fmt:formatNumber value="${prestamo.montoPorCuota}"
										type="number" minFractionDigits="2" maxFractionDigits="2" />
								</p>
								<p class="card-text">
									<strong>Plazo:</strong> ${prestamo.plazoMeses} Meses
								</p>
								<p class="card-text">
									<strong>Cuotas Pagadas:</strong>
									${prestamo.cuotasPagadas} de
									${prestamo.cantidadCuotas}
								</p>
								<p class="card-text">
									<strong>Saldo Pendiente:</strong> $
									<fmt:formatNumber
										value="${(prestamo.cantidadCuotas-prestamo.cuotasPagadas)*prestamo.montoPorCuota}"
										type="number" minFractionDigits="2" maxFractionDigits="2" />
								</p>
								<p class="card-text">
									<strong>Estado:</strong> <span class="badge bg-secondary">
										${prestamo.estadoAutorizacion} </span>
								</p>

								<div class="mt-3 d-grid gap-2 d-md-block">
									<c:if test="${prestamo.pagable}">
										<a
											href="${pageContext.request.contextPath}/GestorPrestamoServlet?accion=pagarCuota&idPrestamo=${prestamo.id_prestamo}"
											class="btn btn-primary btn-sm"> <i
											class="bi bi-cash-coin"></i> Pagar Siguiente Cuota
										</a>
										<a
											href="${pageContext.request.contextPath}/GestorPrestamoServlet?accion=cancelarPrestamo&idPrestamo=${prestamo.id_prestamo}"
											class="btn btn-danger btn-sm"> <i
											class="bi bi-cash-coin"></i> Cancelar Prestamo
										</a>
									</c:if>
								</div>
							</div>
							<div class="card-footer text">Solicitado el:
								${prestamo.fechaSolicitud}</div>
						</div>
					</div>
				</c:forEach>
			</c:when>
			<c:otherwise>
				<div class="col-12">
					<div class="alert alert-info text-center" role="alert">No
						tienes préstamos solicitados en este momento.</div>
				</div>
			</c:otherwise>
		</c:choose>
	</div>
</div>