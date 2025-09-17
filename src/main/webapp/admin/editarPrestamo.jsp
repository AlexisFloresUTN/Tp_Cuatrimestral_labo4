<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Editar Préstamo</title>
</head>
<body>

	<div class="container py-4">

		<h2 class="mb-4" style="color: black">Gestionar Solicitud de
			Préstamo</h2>
		<form action="${pageContext.request.contextPath}/GestorCuentaServlet"
			method="post">
			<input type="hidden" name="accion" value="actualizarPrestamo" /> <input
				type="hidden" name="id_prestamo" value="${prestamo.id_prestamo}" />

			<div class="row">
				<div class="col-md-6">
					<div class="mb-3">
						<label class="form-label">ID del Préstamo</label> <input
							type="text" class="form-control" value="${prestamo.id_prestamo}"
							readonly disabled>
					</div>
				</div>
				<div class="col-md-6">
					<div class="mb-3">
						<label class="form-label">ID del Cliente</label> <input
							type="text" class="form-control" value="${prestamo.id_cliente}"
							readonly disabled>
					</div>
				</div>
			</div>

			<div class="row">
				<div class="col-md-6">
					<div class="mb-3">
						<label class="form-label">Importe Pedido</label>
						<div class="input-group">
							<span class="input-group-text">$</span>
							<input type="text" class="form-control" name="importePedido"
								value="${prestamo.importePedido}">
						</div>
					</div>
				</div>
				<div class="col-md-6">
					<div class="mb-3">
						<label class="form-label">Importe Total a Pagar</label>
						<div class="input-group">
							<span class="input-group-text">$</span>
							<input type="text" class="form-control" name="importeAPagar"
								value="${prestamo.importeAPagar}">
						</div>
					</div>
				</div>
			</div>

			<div class="row">
				<div class="col-md-6">
					<div class="mb-3">
						<label class="form-label">Plazo</label>
						<div class="input-group">
							<input type="text" class="form-control" name="plazoMeses"
								value="${prestamo.plazoMeses}"> <span
								class="input-group-text">meses</span>
						</div>
					</div>
				</div>
				<div class="col-md-6">
					<div class="mb-3">
						<label class="form-label">Monto por Cuota</label>
						<div class="input-group">
							<span class="input-group-text">$</span>
							<input type="text" class="form-control" name="montoPorCuota"
								value="${prestamo.montoPorCuota}">
						</div>
					</div>
				</div>
			</div>

			<hr class="my-4">
			<div class="mb-3">
				<label for="estadoAutorizacion" class="form-label fw-bold">Estado
					de la Autorización</label> <select id="estadoAutorizacion"
					name="estadoAutorizacion" class="form-select form-select-lg">
					<option value="Pendiente"
						${prestamo.estadoAutorizacion == 'Pendiente' ? 'selected' : ''}>Pendiente</option>
					<option value="Aprobado"
						${prestamo.estadoAutorizacion == 'Aprobado' ? 'selected' : ''}>Aprobado</option>
					<option value="Rechazado"
						${prestamo.estadoAutorizacion == 'Rechazado' ? 'selected' : ''}>Rechazado</option>
				</select>
			</div>

			<div class="mt-4">
				<button type="submit" class="btn btn-primary">Guardar
					Cambios</button>
				<a
					href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=listarPrestamos"
					class="btn btn-secondary ms-2">Cancelar</a>
			</div>
		</form>

	</div>

</body>
</html>