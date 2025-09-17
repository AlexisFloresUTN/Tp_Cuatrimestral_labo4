<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<div class="row text-center">
	<c:forEach var="item" items="${listaResultados}">
		<c:if test="${item.estado == 'Activos'}">
			<div class="col-md-6">
				<div class="alert alert-info p-4">
					<h4 class="alert-heading">Clientes Activos</h4>
					<p class="display-6 fw-bold mb-0">${item.cantidad}</p>
				</div>
			</div>
		</c:if>
		<c:if test="${item.estado == 'Inactivos'}">
			<div class="col-md-6">
				<div class="alert alert-warning p-4">
					<h4 class="alert-heading">Clientes Inactivos</h4>
					<p class="display-6 fw-bold mb-0">${item.cantidad}</p>
				</div>
			</div>
		</c:if>
	</c:forEach>
</div>