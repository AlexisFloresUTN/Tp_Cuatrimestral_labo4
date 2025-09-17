<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div class="container py-4">
	<h2 class="mb-4" style="color: black">Editar Movimiento</h2>
	<c:if test="${not empty mensajeError}">
		<div class="alert alert-danger" role="alert">${mensajeError}</div>
	</c:if>
	<form
		action="${pageContext.request.contextPath}/GestorCuentaServlet"
		method="post">

		<input type="hidden" name="accion" value="actualizarMovimiento" /> <input
			type="hidden" name="id_movimiento" value="${movimiento.id}" />

		<div class="row">
			<div class="col-md-4">
				<div class="mb-3">
					<label class="form-label">ID del Movimiento</label> <input
						type="text" class="form-control" value="${movimiento.id}" readonly
						disabled>
				</div>
			</div>
			<div class="col-md-4">
				<div class="mb-3">
					<label class="form-label">ID de la Cuenta</label> <input
						type="text" class="form-control" value="${movimiento.idCuenta}"
						readonly disabled>
				</div>
			</div>
			<div class="col-md-4">
				<div class="mb-3">
					<label class="form-label">Fecha del Movimiento</label> <input
						type="text" class="form-control" value="${movimiento.fecha}"
						readonly disabled>
				</div>
			</div>
		</div>

		<hr class="my-4">
		<div class="mb-3">
			<label for="detalle" class="form-label fw-bold">Detalle /
				Concepto</label> <input type="text" id="detalle" name="detalle"
				class="form-control" value="${movimiento.descripcion}" required>
		</div>

		<div class="mb-3">
			<label for="importe" class="form-label fw-bold">Importe</label>
			<div class="input-group">
				<span class="input-group-text">$</span> <input type="number"
					step="0.01" id="importe" name="importe" class="form-control"
					value="${movimiento.monto}" required>
			</div>
		</div>

		<div class="mb-3">
			<label for="tipoMovimiento" class="form-label fw-bold">Tipo
				de Movimiento</label> <select id="tipoMovimiento" name="id_tipoMovimiento"
				class="form-select" required>
				<option value="">Seleccione un tipo...</option>
				<c:forEach var="tipo" items="${listaTiposMovimiento}">
					<option value="${tipo.id}"
						${movimiento.tipoMovimiento.id == tipo.id ? 'selected' : ''}>
						${tipo.descripcion}</option>
				</c:forEach>
			</select>
		</div>

		<div class="mt-4">
			<button type="submit" class="btn btn-primary">Guardar
				Cambios</button>
			<a href="javascript:history.back()" class="btn btn-secondary ms-2">Cancelar
				y Volver</a>
		</div>
	</form>
</div>