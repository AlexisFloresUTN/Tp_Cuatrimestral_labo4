<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet" />
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" />

<div class="container mt-4 mb-5">

	<div class="d-flex align-items-center mb-4">
		<i class="bi bi-person-vcard display-4 text-primary me-3"></i>
		<div>
			<h2 class="mb-0">Detalle del Cliente</h2>
			<p class="text-muted mb-0">Información completa del cliente
				registrado.</p>
		</div>
	</div>


	<div class="row">

		<div class="col-lg-7">


			<div class="card shadow-sm mb-4">
				<div class="card-header bg-light fw-bold">
					<i class="bi bi-person-fill me-2"></i>Información Personal
				</div>
				<div class="list-group list-group-flush">
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Nombre Completo</span> <strong class="text-end">${cliente.nombre}
							${cliente.apellido}</strong>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>DNI</span> <strong>${cliente.dni}</strong>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>CUIL</span> <strong>${cliente.cuil}</strong>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Fecha de Nacimiento</span> <strong><fmt:formatDate
								value="${cliente.fechaNacimiento}" pattern="dd/MM/yyyy" /></strong>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Nacionalidad</span> <strong>${cliente.nacionalidad.descripcion}</strong>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Sexo</span> <strong>${cliente.genero.descripcion}</strong>
					</div>
				</div>
			</div>



			<div class="card shadow-sm mb-4">
				<div class="card-header bg-light fw-bold">
					<i class="bi bi-telephone-fill me-2"></i>Información de Contacto y
					Domicilio
				</div>
				<div class="list-group list-group-flush">
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Correo Electrónico</span> <strong class="text-primary">${cliente.mail}</strong>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Teléfono</span> <strong>${cliente.telefono}</strong>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Domicilio</span> <strong class="text-end">
							${cliente.localidad.descripcion}
							(${cliente.provincia.descripcion})</strong>
					</div>
				</div>
			</div>
		</div>




		<div class="col-lg-5">

			<div class="card shadow-sm mb-4">
				<div class="card-header bg-light fw-bold">
					<i class="bi bi-key-fill me-2"></i>Datos de Acceso
				</div>
				<div class="list-group list-group-flush">
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>ID de Cliente</span> <span
							class="badge bg-secondary rounded-pill">${cliente.id}</span>
					</div>
					<div
						class="list-group-item d-flex justify-content-between align-items-center">
						<span>Nombre de Usuario</span> <strong>${cliente.usuario.nombreUsuario}</strong>
					</div>
				</div>
			</div>


		</div>
	</div>


	<div class="mt-4">
		<button onclick="history.back()" class="btn btn-secondary">Volver</button>
	</div>
</div>