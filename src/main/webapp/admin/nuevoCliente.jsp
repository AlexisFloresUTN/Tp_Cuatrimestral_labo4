<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<div class="container py-4">
	<h2 class="mb-4 text-center">Nuevo Cliente</h2>

	<div class="row justify-content-center">
		<div class="col-md-10 col-lg-8">
			<div class="card shadow-sm border-0">
				<div class="card-header bg-primary text-white">
					<h5 class="mb-0">Datos del Cliente</h5>
				</div>
				<div class="card-body bg-light">
					<form id="formNuevoCliente"
						action="${pageContext.request.contextPath}/GestorClienteServlet"
						method="post">
						<input type="hidden" name="accion" value="guardarNuevoCliente" />
						<input type="hidden" name="id" value="" />
						<h6 class="text-muted mb-3">Identificación Personal</h6>
						<div class="row">
							<div class="col-12 col-md-6 mb-3">
								<label for="nombre" class="form-label text-dark">Nombre</label>
								<input type="text" class="form-control" id="nombre"
									name="nombre" placeholder="Ej: Juan" required>
							</div>
							<div class="col-12 col-md-6 mb-3">
								<label for="apellido" class="form-label text-dark">Apellido</label>
								<input type="text" class="form-control" id="apellido"
									name="apellido" placeholder="Ej: Pérez" required>
							</div>
							<div class="col-12 col-md-6 mb-3">
								<label for="dni" class="form-label text-dark">DNI</label> <input
									type="text" class="form-control" id="dni" name="dni"
									placeholder="Sin puntos ni espacios" required>
							</div>
							<div class="col-12 col-md-6 mb-3">
								<label for="cuil" class="form-label text-dark">CUIL</label> <input
									type="text" class="form-control" id="cuil" name="cuil"
									placeholder="Sin guiones ni espacios" required>
							</div>
						</div>
						<hr class="my-4">
						<h6 class="text-muted mb-3">Datos Demográficos</h6>
						<div class="row">
							<div class="col-12 col-md-4 mb-3">
								<label for="fechaNacimiento" class="form-label text-dark">Fecha
									de Nacimiento</label> <input type="date" class="form-control"
									id="fechaNacimiento" name="fechaNacimiento" required>
							</div>
							<div class="col-12 col-md-4 mb-3">
								<label for="genero" class="form-label text-dark">Género</label>
								<select class="form-select" id="genero" name="genero" required>
									<option value="" selected disabled>Seleccionar...</option>
									<c:forEach var="gen" items="${listaGeneros}">
										<option value="${gen.id}">${gen.descripcion}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-12 col-md-4 mb-3">
								<label for="nacionalidad" class="form-label text-dark">Nacionalidad</label>
								<select class="form-select" id="nacionalidad"
									name="nacionalidad" required>
									<option value="" selected disabled>Seleccionar...</option>
									<c:forEach var="nac" items="${listaNacionalidades}">
										<option value="${nac.id}">${nac.descripcion}</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<hr class="my-4">
						<h6 class="text-muted mb-3 ">Contacto y Ubicación</h6>
						<div class="row">
							<div class="col-12 col-md-6 mb-3">
								<label for="correo" class="form-label text-dark">Correo
									Electrónico</label> <input type="email" class="form-control"
									id="correo" name="mail" placeholder="ejemplo@correo.com"
									required>
							</div>
							<div class="col-12 col-md-6 mb-3">
								<label for="telefono" class="form-label text-dark">Teléfono</label>
								<input type="tel" class="form-control" id="telefono"
									name="telefono" placeholder="Ej: 1122334455" required>
							</div>
							<div class="col-12 col-md-6 mb-3">
								<label for="provincia" class="form-label text-dark">Provincia</label>
								<select class="form-select" id="provincia" name="provincia"
									required>
									<option value="" selected disabled>Seleccionar...</option>
									<c:forEach var="prov" items="${listaProvincias}">
										<option value="${prov.id}">${prov.descripcion}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-12 col-md-6 mb-3">
								<label for="localidad" class="form-label text-dark">Localidad</label>
								<select class="form-select" id="localidad" name="localidad"
									required>
									<option value="" selected disabled>Seleccionar...</option>
									<c:forEach var="loc" items="${listaLocalidades}">
										<option value="${loc.id}">${loc.descripcion}</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<c:if test="${not empty mensajeError}">
							<div class="alert alert-danger" role="alert">
								${mensajeError}</div>
						</c:if>
						<div class="d-flex justify-content-end gap-2 mt-4">

							<a
								href="${pageContext.request.contextPath}/GestorClienteServlet?accion=listarClientes"
								class="btn btn-secondary"> Cancelar </a>
							<button type="button" class="btn btn-primary"
								data-bs-toggle="modal" data-bs-target="#confirmacionModal">
								Guardar Cliente</button>
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>
</div>

<div class="modal fade" id="confirmacionModal" tabindex="-1"
	aria-labelledby="modalLabel" aria-hidden="true">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="modalLabel">Confirmación de
					Seguridad</h5>
				<button type="button" class="btn-close" data-bs-dismiss="modal"
					aria-label="Close"></button>
			</div>
			<div class="modal-body">
				<p>Para confirmar la creación de este nuevo cliente, por favor
					ingrese su contraseña de administrador.</p>

				<div class="mb-3">
					<label for="adminPass1" class="form-label">Contraseña</label> <input
						type="password" class="form-control" id="adminPass1" required>
				</div>
				<div class="mb-3">
					<label for="adminPass2" class="form-label">Repetir
						Contraseña</label> <input type="password" class="form-control"
						id="adminPass2" required>
				</div>
				<div id="errorModal" class="text-danger small"></div>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-secondary"
					data-bs-dismiss="modal">Cancelar</button>
				<button type="button" class="btn btn-primary"
					id="btnConfirmarGuardado">Confirmar y Guardar</button>
			</div>
		</div>
	</div>
</div>

<script>
	document
			.addEventListener(
					'DOMContentLoaded',
					function() {
						const btnConfirmar = document
								.getElementById('btnConfirmarGuardado');
						btnConfirmar
								.addEventListener(
										'click',
										function() {
											const pass1 = document
													.getElementById('adminPass1').value;
											const pass2 = document
													.getElementById('adminPass2').value;
											const errorDiv = document
													.getElementById('errorModal');
											const formPrincipal = document
													.getElementById('formNuevoCliente');
											if (pass1.trim() === ''
													|| pass2.trim() === '') {
												errorDiv.textContent = 'Por favor, complete ambos campos de contraseña.';
												return;
											}
											if (pass1 !== pass2) {
												errorDiv.textContent = 'Las contraseñas no coinciden.';
												return;
											}
											const hiddenInput = document
													.createElement('input');
											hiddenInput.type = 'hidden';
											hiddenInput.name = 'adminPassword';
											hiddenInput.value = pass1;
											formPrincipal
													.appendChild(hiddenInput);
											formPrincipal.submit();
										});
					});
</script>