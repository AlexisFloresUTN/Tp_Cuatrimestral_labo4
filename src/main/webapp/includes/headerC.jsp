<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<nav class="navbar navbar-expand-lg custom-header navbar-dark">
	<div class="container-fluid">
		<a class="navbar-brand" href="${pageContext.request.contextPath}/HomeClienteServlet?accion=inicio">Home banking</a>
		<button class="navbar-toggler" type="submit" data-bs-toggle="collapse"
			data-bs-target="#navbarNav" aria-controls="navbarNav"
			aria-expanded="false" aria-label="Toggle navigation">
			<span class="navbar-toggler-icon"></span>
		</button>
		<div class="collapse navbar-collapse" id="navbarNav">
			<ul class="navbar-nav ms-auto">
				<li class="nav-item dropdown"><c:if
						test="${sessionScope.usuario != null}">
						<a class="nav-link dropdown-toggle d-flex align-items-center"
							href="#" role="button" data-bs-toggle="dropdown"
							aria-expanded="false"> <img
							src="https://cdn-icons-png.flaticon.com/512/149/149071.png"
							width="30" height="30" class="rounded-circle me-2">
							${sessionScope.usuario.nombreUsuario}
						</a>
					</c:if>
					<ul class="dropdown-menu dropdown-menu-end">
						<li><a class="dropdown-item" href="${pageContext.request.contextPath}/HomeClienteServlet?accion=verPerfil">Perfil</a></li>
						<li><hr class="dropdown-divider"></li>
						<li><a class="dropdown-item text-danger"
							href="${pageContext.request.contextPath}/LogoutServlet">Desconectar</a></li>
					</ul></li>
			</ul>
		</div>
	</div>
</nav>