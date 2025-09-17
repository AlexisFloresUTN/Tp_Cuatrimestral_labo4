<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<div class="container mt-5">
    <div class="card bg-light shadow rounded">
        <div class="card-body">
            <h2 class="text-primary text-center mb-4">Crear Nueva Cuenta</h2>

            <form action="${pageContext.request.contextPath}/GestorCuentaServlet" method="post">
                <input type="hidden" name="accion" value="guardarNuevaCuenta">

                <div class="row">
                 
                    <div class="col-md-6">
                 
                        <div class="mb-3">
                            <label for="clienteId" class="form-label text-dark">Cliente</label>
                            <select class="form-select bg-white" id="clienteId" name="clienteId" required>
                                <option value="">Seleccione un cliente</option>
                                <c:forEach var="cliente" items="${listaClientes}">
                                    <option value="${cliente.id}">${cliente.nombre} ${cliente.apellido} (DNI: ${cliente.dni})</option>
                                </c:forEach>
                            </select>
                        </div>

                        
                        <div class="mb-3">
                            <label for="tipoCuenta" class="form-label text-dark">Tipo de Cuenta</label>
                            <select class="form-select bg-white" id="tipoCuenta" name="tipoCuenta" required>
                                <option value="">Seleccione un tipo</option>
                                <option value="Caja de ahorro">Caja de ahorro</option>
                                <option value="Cuenta corriente">Cuenta corriente</option>
                            </select>
                        </div>

                        
                        <div class="mb-3">
                            <label for="fechaCreacion" class="form-label text-dark">Fecha de Creación</label>
                            <input type="date" class="form-control bg-white" id="fechaCreacion" name="fechaCreacion" value="${fechaActual}" required>
                        </div>
                    </div>

                   
                    <div class="col-md-6">
                       
                        <div class="mb-3">
                            <label class="form-label text-dark">Monto Inicial</label>
                            <input type="number" class="form-control bg-white" name="montoInicial" value="10000" readonly>
                        </div>

                       
                        <div class="mb-3">
                            <label class="form-label text-dark">N° de Cuenta</label>
                            <input type="text" class="form-control bg-white" value="Generado automáticamente" disabled>
                        </div>

                   
                        <div class="mb-3">
                            <label class="form-label text-dark">CBU</label>
                            <input type="text" class="form-control bg-white" value="Generado automáticamente" disabled>
                        </div>
                    </div>
                </div>

                <div class="text-center">
                    <button type="submit" class="btn btn-success px-4">Guardar Cuenta</button>
                </div>
            </form>
        </div>
    </div>
</div>

