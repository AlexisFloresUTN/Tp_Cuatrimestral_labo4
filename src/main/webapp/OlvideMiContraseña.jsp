<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Recuperar Contraseña - Home Banking</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
</head>
<body>

	<section class="vh-100" style="background-color: #9A616D;">
		<div class="container py-5 h-100">
			<div
				class="row d-flex justify-content-center align-items-center h-100">
				<div class="col col-xl-10">
					<div class="card" style="border-radius: 1rem;">
						<div class="row g-0">
							<div class="col-md-6 col-lg-5 d-none d-md-block">
								<img
									src="https://mdbootstrap.com/img/new/ecommerce/vertical/004.jpg"
									alt="login form" class="img-fluid"
									style="border-radius: 1rem 0 0 1rem; height: 100%;" />
							</div>
							<div class="col-md-6 col-lg-7 d-flex align-items-center">
								<div class="card-body p-4 p-lg-5 text-black">

									<form method="post"
										action="${pageContext.request.contextPath}/HomeClienteServlet">
										<input type="hidden" name="accion"
											value="recuperarContrasenia">

										<div class="d-flex align-items-center mb-3 pb-1"></div>

										<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Recupera
											tu cuenta</h5>
										<p class="small mb-4">Ingresa tu DNI y correo para recibir
											tus credenciales.</p>

										<div data-mdb-input-init class="form-outline mb-4">
											<input type="text" id="dni" name="dni"
												class="form-control form-control-lg" required /> <label
												class="form-label" for="dni">DNI</label>
										</div>

										<div data-mdb-input-init class="form-outline mb-4">
											<input type="email" id="correo" name="correo"
												class="form-control form-control-lg" required /> <label
												class="form-label" for="correo">Correo Electrónico</label>
										</div>

										<div class="pt-1 mb-4">
											<button data-mdb-button-init data-mdb-ripple-init
												class="btn btn-dark btn-lg btn-block" type="submit">Enviar
												Correo</button>
										</div>

										<a href="${pageContext.request.contextPath}/login.jsp"
											class="small text-muted">Volver al inicio de sesión</a>
									</form>

								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</section>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>