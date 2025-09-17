<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<div class="container-fluid py-4">
	<div
		class="d-flex justify-content-between align-items-center mb-4 flex-wrap">
		<div>
			<h1 class="h2">
				<i class="bi bi-person-lines-fill text-primary"></i> Mi Perfil
			</h1>
			<p class="text-muted">Visualiza tu información y actualiza tus
				datos de contacto y seguridad.</p>
		</div>
		<button id="btnEditarPerfil" class="btn btn-primary">
			<i class="bi bi-pencil-square"></i> Editar Mis Datos
		</button>
	</div>
	<c:if test="${not empty mensajeExito}">
		<div class="alert alert-success">${mensajeExito}</div>
	</c:if>
	<c:if test="${not empty mensajeError}">
		<div class="alert alert-danger">${mensajeError}</div>
	</c:if>
	<form id="formPerfil"
		action="${pageContext.request.contextPath}/HomeClienteServlet"
		method="POST">
		<input type="hidden" name="accion" value="actualizarPerfil">
		<div class="row g-4">
			<div class="col-lg-8">
				<div class="shadow-sm profile-card mb-4">
					<div class="card-header">
						<i class="bi bi-person-badge"></i> Datos Personales
					</div>
					<div class="card-body">
						<div class="row">
							<div class="col-md-6 mb-3">
								<label class="form-label">Nombre y Apellido</label>
								<p class="form-control-plaintext ps-0">${cliente.nombre}
									${cliente.apellido}</p>
							</div>
							<div class="col-md-6 mb-3">
								<label class="form-label">DNI</label>
								<p class="form-control-plaintext ps-0">${cliente.dni}</p>
							</div>
						</div>
					</div>
				</div>
				<div class=" shadow-sm profile-card">
					<div class="card-header">
						<i class="bi bi-telephone"></i> Datos de Contacto
					</div>
					<div class="card-body">
						<div class="row">
							<div class="col-md-6 mb-3">
								<label for="mail" class="form-label">Correo Electrónico</label>
								<input type="email" class="form-control" id="mail" name="mail"
									value="${cliente.mail}" required readonly maxlength="49">
							</div>
							<div class="col-md-6 mb-3">
								<label for="telefono" class="form-label">Teléfono</label> <input
									type="tel" class="form-control" id="telefono" name="telefono"
									value="${cliente.telefono}" required readonly maxlength="14">
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="col-lg-4">
				<div class="shadow-sm profile-card">
					<div class="card-header">
						<i class="bi bi-shield-lock"></i> Seguridad
					</div>
					<div class="card-body">
						<p class="small text-muted">Para cambiar tu contraseña,
							ingresa tu contraseña actual y luego la nueva.</p>
						<div class="mb-3">
							<label for="passActual" class="form-label">Contraseña
								Actual</label> <input type="password" class="form-control"
								id="passActual" name="passActual" disabled>
						</div>
						<div class="mb-3">
							<label for="passNueva" class="form-label">Nueva
								Contraseña</label>
							<div class="input-group">
								<input type="password" class="form-control" id="passNueva"
									name="passNueva" disabled maxlength="24">
								<button class="btn btn-outline-secondary" type="button"
									id="togglePassword">
									<i class="bi bi-eye"></i>
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div id="botonesEdicion" class="text-end mt-4" style="display: none;">
			<button type="button" id="btnCancelar" class="btn btn-secondary me-2">Cancelar</button>
			<button type="submit" class="btn btn-primary">
				<i class="bi bi-check-circle"></i> Guardar Cambios
			</button>
		</div>
	</form>
</div>

<script>
document.addEventListener('DOMContentLoaded', function() {
    const btnEditar = document.getElementById('btnEditarPerfil');
    const btnCancelar = document.getElementById('btnCancelar');
    const botonesEdicion = document.getElementById('botonesEdicion');
    const form = document.getElementById('formPerfil');
    
   
    const camposEditables = form.querySelectorAll('input[name="mail"], input[name="telefono"], input[name="direccion"], input[name="passActual"], input[name="passNueva"]');

    
    const togglePasswordBtn = document.getElementById('togglePassword');
    const passNuevaInput = document.getElementById('passNueva');
    togglePasswordBtn.addEventListener('click', function() {
        const type = passNuevaInput.getAttribute('type') === 'password' ? 'text' : 'password';
        passNuevaInput.setAttribute('type', type);
        this.querySelector('i').classList.toggle('bi-eye');
        this.querySelector('i').classList.toggle('bi-eye-slash');
    });

    function activarModoEdicion() {
        btnEditar.style.display = 'none';
        botonesEdicion.style.display = 'block';
        
        camposEditables.forEach(campo => {
            campo.disabled = false;
            campo.readOnly = false;
            if (campo.type !== 'password') {
                campo.classList.add('bg-white'); 
            }
        });
    }

    function desactivarModoEdicion() {
        btnEditar.style.display = 'block';
        botonesEdicion.style.display = 'none';

        camposEditables.forEach(campo => {
            campo.disabled = true;
            campo.readOnly = true;
            campo.classList.remove('bg-white');
        });
 
        document.getElementById('passActual').value = '';
        passNuevaInput.value = '';
        if (passNuevaInput.type === 'text') { 
            togglePasswordBtn.click();
        }
    }

    btnEditar.addEventListener('click', activarModoEdicion);
    btnCancelar.addEventListener('click', function() {
        desactivarModoEdicion();
     
    });
});
</script>