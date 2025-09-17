<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<div class="container mt-5">
	<div class="card shadow-sm mb-4">
		<div class="card-header bg-info text-white">
			<h4 class="mb-0">
				<i class="bi bi-graph-up me-2"></i>Generador de Reportes
			</h4>
		</div>
		<div class="card-body">
			<ul class="nav nav-tabs" id="reporteTabs" role="tablist">
				<li class="nav-item" role="presentation">
					<button class="nav-link active" id="ingresos-egresos-tab"
						data-bs-toggle="tab" data-bs-target="#ingresos-egresos"
						type="button" role="tab">Ingresos/Egresos</button>
				</li>
				<li class="nav-item" role="presentation">
					<button class="nav-link" id="estado-prestamos-tab"
						data-bs-toggle="tab" data-bs-target="#estado-prestamos"
						type="button" role="tab">Estado de Préstamos</button>
				</li>
				<li class="nav-item" role="presentation">
					<button class="nav-link" id="clientes-activos-tab"
						data-bs-toggle="tab" data-bs-target="#clientes-activos"
						type="button" role="tab">Clientes Activos</button>
				</li>
			</ul>

			<div class="tab-content" id="reporteTabsContent">

				<div class="tab-pane fade show active" id="ingresos-egresos"
					role="tabpanel">
					<form method="post"
						action="${pageContext.request.contextPath}/GestorMovimientoServlet"
						class="py-3">
						<input type="hidden" name="accion"
							value="generarReportesIngresosEgresos">
						<div class="row align-items-end g-3">
							<div class="col-md-4">
								<label for="fechaDesde1" class="form-label">Fecha Desde:</label><input
									type="date" class="form-control" id="fechaDesde1"
									name="fechaDesde" required>
							</div>
							<div class="col-md-4">
								<label for="fechaHasta1" class="form-label">Fecha Hasta:</label><input
									type="date" class="form-control" id="fechaHasta1"
									name="fechaHasta" required>
							</div>
							<div class="col-md-4">
								<button type="submit" class="btn btn-primary w-100">Generar</button>
							</div>
						</div>
					</form>
				</div>

				<div class="tab-pane fade" id="estado-prestamos" role="tabpanel">
					<form method="post"
						action="${pageContext.request.contextPath}/GestorPrestamoServlet"
						class="py-3">
						<input type="hidden" name="accion"
							value="generarReporteEstadoPrestamos">
						<div class="row align-items-end g-3">
							<div class="col-md-4">
								<label for="fechaDesde2" class="form-label">Fecha Desde:</label><input
									type="date" class="form-control" id="fechaDesde2"
									name="fechaDesde" required>
							</div>
							<div class="col-md-4">
								<label for="fechaHasta2" class="form-label">Fecha Hasta:</label><input
									type="date" class="form-control" id="fechaHasta2"
									name="fechaHasta" required>
							</div>
							<div class="col-md-4">
								<button type="submit" class="btn btn-primary w-100">Generar</button>
							</div>
						</div>
					</form>
				</div>
				<div class="tab-pane fade" id="clientes-activos" role="tabpanel">
					<form method="post"
						action="${pageContext.request.contextPath}/GestorClienteServlet"
						class="py-3">
						<input type="hidden" name="accion"
							value="generarReporteClientesActivos">
						<div class="d-grid">
							<button type="submit" class="btn btn-primary">Generar
								Reporte de Clientes</button>
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>

	<c:if test="${not empty reporteGenerado}">
		<div class="card shadow-sm mt-4">
			<div class="card-header">
				<h5 class="mb-0">Resultados del Reporte: ${tituloReporte}</h5>
				<c:if test="${not empty fechaDesdeParam}">
					<small class="text">Período del ${fechaDesdeParam} al
						${fechaHastaParam}</small>
				</c:if>
			</div>
			<div class="card-body">
				<c:import url="${rutaResultadoJSP}" />
			</div>
		</div>
	</c:if>
</div>