<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<title>Ingresar - Home Banking</title>
</head>
<body>

	<main>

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
										alt="Trendy Pants and Shoes" alt="login form"
										class="img-fluid"
										style="border-radius: 1rem 0 0 1rem; height: 100%;" />
								</div>
								<div class="col-md-6 col-lg-7 d-flex align-items-center">
									<div class="card-body p-4 p-lg-5 text-black">
										<form action="${pageContext.request.contextPath}/LoginServlet" method="post">
											<c:if test="${not empty mensajeExito}">
												<div class="alert alert-success" role="alert">
													${mensajeExito}
												</div>
											</c:if>
											<c:if test="${not empty mensajeError}">
												<div class="alert alert-danger" role="alert">
													${mensajeError}
												</div>
											</c:if>
											
											<div class="d-flex align-items-center mb-3 pb-1"></div>
											<h5 class="fw-normal mb-3 pb-3" style="letter-spacing: 1px;">Entrá
												en tu cuenta</h5>
											<div data-mdb-input-init class="form-outline mb-4">
												<input name="txtUsuario" type="text" id="form2Example17"
													class="form-control form-control-lg" /> <label
													class="form-label" for="form2Example17">Usuario</label>
											</div>

											<div data-mdb-input-init class="form-outline mb-4">
												<input name="txtPassword" type="password" id="form2Example27"
													class="form-control form-control-lg" /> <label
													class="form-label" for="form2Example27">Contraseña</label>
											</div>

											<div class="pt-1 mb-4">
												<button data-mdb-button-init data-mdb-ripple-init
												name="btnEnviar" class="btn btn-dark btn-lg btn-block" type="submit">Login</button>
											</div>

											<a class="small text-muted" href="OlvideMiContraseña.jsp">Olvidaste tu
												contraseña?</a>
											<a href="#!" class="small text-muted">Terminos de uso.</a> <a
												href="#!" class="small text-muted">Politica de
												privacidad</a>
										</form>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</section>
	</main>
</body>
</html>