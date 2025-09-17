<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<div class="container mt-4 mb-5">
	<div class="card shadow-sm border-primary">
		<div class="card-header bg-primary text-white">
			<h4 class="mb-0">
				<i class="bi bi-shield-check me-2"></i>Confirmar Transferencia
			</h4>
		</div>
		<div class="card-body p-4">
			<p class="lead">Por favor, revise que los datos sean correctos
				antes de confirmar.</p>

			<ul class="list-group list-group-flush mb-4">
				<li class="list-group-item"><strong>Cuenta Origen:</strong><br>
					${transferencia.cuentaOrigen.tipoCuenta.descripcion} - N°
					...${transferencia.cuentaOrigen.numeroCuenta.substring(transferencia.cuentaOrigen.numeroCuenta.length() - 4)}
				</li>
				<li class="list-group-item"><strong>Cuenta Destino
						(CBU):</strong><br> ${transferencia.cuentaDestino.CBU}</li>
				<li class="list-group-item"><strong>Titular Destino:</strong><br>
					<span class="fw-bold">${transferencia.cuentaDestino.cliente.nombre}
						${transferencia.cuentaDestino.cliente.apellido}</span></li>
				<li class="list-group-item"><strong>Concepto:</strong><br>
					${empty transferencia.concepto ? 'Sin concepto' : transferencia.concepto}
				</li>
				<li class="list-group-item text-end"><span class="h5">Monto
						a transferir:</span><br> <span
					class="display-6 fw-bold text-success"> <fmt:formatNumber
							value="${transferencia.importe}" type="currency"
							currencySymbol="$ " />
				</span></li>
			</ul>




			<form method="post"
				action="${pageContext.request.contextPath}/GestorTransferenciaServlet">
				<input type="hidden" name="accion" value="confirmarYRealizar" /> <input
					type="hidden" name="idCuentaOrigen"
					value="${transferencia.cuentaOrigen.id}"> <input
					type="hidden" name="cbuCuentaDestino"
					value="${transferencia.cuentaDestino.CBU}"> <input
					type="hidden" name="monto" value="${transferencia.importe}">
				<input type="hidden" name="concepto"
					value="${transferencia.concepto}">

				<div class="d-flex justify-content-end gap-2">

					<a href="javascript:history.back()" class="btn btn-secondary">
						Volver </a>

					<button type="submit" class="btn btn-primary">Confirmar y
						Transferir</button>
				</div>
			</form>
		</div>
	</div>
</div>