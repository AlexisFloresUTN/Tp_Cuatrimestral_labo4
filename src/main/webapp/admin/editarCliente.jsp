<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet" />
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" />


<c:if test="${not empty alerta}">
	<div class="alert alert-success alert-dismissible fade show mt-3"
		role="alert">
		<i class="bi bi-check-circle-fill"></i> ${alerta}
		<button type="button" class="btn-close" data-bs-dismiss="alert"
			aria-label="Cerrar"></button>
	</div>
</c:if>


<div class="container mt-4 mb-5">
	<div class="d-flex align-items-center mb-4">
		<i class="bi bi-pencil-square display-4 text-primary me-3"></i>
		<div>
			<h2 class="mb-0">Editar Cliente: ${cliente.nombre}
				${cliente.apellido}</h2>
			<p class="text-muted mb-0">Modifique los datos del cliente o
				realice acciones administrativas.</p>
		</div>
	</div>

	<div class="card shadow-sm">
		<div class="card-header bg-light fw-bold">
			<i class="bi bi-person-lines-fill"></i> Formulario de Datos
		</div>
		<div class="card-body p-4">
			<form
				action="${pageContext.request.contextPath}/GestorClienteServlet"
				method="post">
				<input type="hidden" name="accion" value="actualizarCliente" /> <input
					type="hidden" name="id" value="${cliente.id}" />

				<div class="row g-3">
					<h5 class="col-12 mt-4 text-secondary">Datos Personales</h5>
					<div class="col-md-6">
						<label for="nombre" class="form-label">Nombre</label> <input
							type="text" class="form-control" id="nombre" name="nombre"
							value="${cliente.nombre}" required>
					</div>
					<div class="col-md-6">
						<label for="apellido" class="form-label">Apellido</label> <input
							type="text" class="form-control" id="apellido" name="apellido"
							value="${cliente.apellido}" required>
					</div>


					<div class="col-md-6">
						<label for="dni" class="form-label">DNI</label> <input type="text"
							class="form-control" id="dni" name="dni_visible"
							value="${cliente.dni}" readonly> <input type="hidden"
							name="dni" value="${cliente.dni}" />
					</div>

					<div class="col-md-6">
						<label for="cuil" class="form-label">Cuil</label> <input
							type="text" class="form-control" id="cuil" name="cuil_visible"
							value="${cliente.cuil}" readonly> <input type="hidden"
							name="cuil" value="${cliente.cuil}" />
					</div>



					<div class="col-md-6">
						<label for="fechaNacimiento" class="form-label">Fecha de
							Nacimiento</label> <input type="date" class="form-control"
							id="fechaNacimiento" name="fechaNacimiento"
							value="<fmt:formatDate value='${cliente.fechaNacimiento}' pattern='yyyy-MM-dd' />"
							required>
					</div>
					<div class="col-md-6">
						<label for="genero" class="form-label">Sexo</label> <select
							id="genero" name="genero" class="form-select" required>
							<c:forEach var="g" items="${listaGeneros}">
								<option value="${g.id}"
									${g.id == cliente.genero.id ? 'selected' : ''}>${g.descripcion}</option>
							</c:forEach>
						</select>
					</div>

					<h5 class="col-12 mt-4 text-secondary">Contacto y Ubicación</h5>
					<div class="col-md-6">
						<label for="mail" class="form-label">Correo Electrónico</label> <input
							type="email" class="form-control" id="mail" name="mail"
							value="${cliente.mail}" required>
					</div>
					<div class="col-md-6">
						<label for="telefono" class="form-label">Teléfono</label> <input
							type="tel" class="form-control" id="telefono" name="telefono"
							value="${cliente.telefono}" required>
					</div>
					<div class="col-md-4">
						<label for="nacionalidad" class="form-label">Nacionalidad</label>
						<select id="nacionalidad" name="nacionalidad" class="form-select"
							required>
							<c:forEach var="n" items="${listaNacionalidades}">
								<option value="${n.id}"
									${n.id == cliente.nacionalidad.id ? 'selected' : ''}>${n.descripcion}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-4">
						<label for="provincia" class="form-label">Provincia</label> <select
							id="provincia" name="provincia" class="form-select" required>

							<c:forEach var="p" items="${listaProvincias}">
								<option value="${p.id}"
									${p.id == cliente.provincia.id ? 'selected' : ''}>${p.descripcion}</option>
							</c:forEach>
						</select>
					</div>
					<div class="col-md-4">
						<label for="localidad" class="form-label">Localidad</label> <select
							id="localidad" name="localidad" class="form-select" required>

							<c:forEach var="l" items="${listaLocalidades}">
								<option value="${l.id}"
									${l.id == cliente.localidad.id ? 'selected' : ''}>${l.descripcion}</option>
							</c:forEach>
						</select>
					</div>
				</div>

				<c:if test="${not empty mensajeError}">
					<div class="alert alert-danger" role="alert">${mensajeError}</div>
				</c:if>
				<div class="d-flex justify-content-end gap-2 mt-4">
					<a
						href="${pageContext.request.contextPath}/GestorClienteServlet?accion=listarClientes"
						class="btn btn-secondary"> Cancelar </a>

					<button type="submit" class="btn btn-primary">
						<i class="bi bi-check-circle"></i> Guardar Cambios
					</button>
				</div>
			</form>
		</div>
	</div>




	<c:choose>
		<c:when test="${cliente.estado == true}">
			<div class="card border-danger shadow-sm mt-4">
				<div class="card-header bg-danger text-white fw-bold">
					<i class="bi bi-exclamation-triangle-fill"></i> Zona de Peligro
				</div>
				<div
					class="card-body d-flex justify-content-between align-items-center flex-wrap">
					<div class="me-3">
						<h5 class="card-title">Dar de Baja al Cliente</h5>
						<p class="card-text mb-0">
							Esta acción cambiará el estado del cliente a <strong>INACTIVO</strong>.
							No podrá operar en el sistema.
						</p>
					</div>
					<form
						action="${pageContext.request.contextPath}/GestorClienteServlet"
						method="POST" class="mt-2 mt-md-0"
						onsubmit="return confirm('¡ACCIÓN IRREVERSIBLE! ¿Está seguro de que desea dar de baja a este cliente?');">
						<input type="hidden" name="accion" value="bajaCliente"> <input
							type="hidden" name="id" value="${cliente.id}">
						<button type="submit" class="btn btn-danger">
							<i class="bi bi-trash-fill"></i> Dar de Baja
						</button>
					</form>
				</div>
			</div>
		</c:when>

		<c:otherwise>
			<div class="card border-success shadow-sm mt-4">
				<div class="card-header bg-success text-white fw-bold">
					<i class="bi bi-check-circle-fill"></i> Acción de Reactivación
				</div>
				<div
					class="card-body d-flex justify-content-between align-items-center flex-wrap">
					<div class="me-3">
						<h5 class="card-title">Dar de Alta al Cliente</h5>
						<p class="card-text mb-0">
							Este cliente se encuentra actualmente INACTIVO. Esta acción
							cambiará su estado a <strong>ACTIVO</strong>.
						</p>
					</div>
					<form
						action="${pageContext.request.contextPath}/GestorClienteServlet"
						method="POST" class="mt-2 mt-md-0"
						onsubmit="return confirm('¿Está seguro de que desea reactivar a este cliente?');">
						<input type="hidden" name="accion" value="altaCliente"> <input
							type="hidden" name="id" value="${cliente.id}">
						<button type="submit" class="btn btn-success">
							<i class="bi bi-arrow-up-circle-fill"></i> Reactivar Cliente
						</button>
					</form>
				</div>
			</div>
		</c:otherwise>
	</c:choose>


</div>