<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Movimientos</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
    <link rel="stylesheet" href="https://cdn.datatables.net/2.0.7/css/dataTables.bootstrap5.css">
</head>
<body>

<div class="container mt-4 mb-5">
    
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="h2 text-primary">
            <i class="bi bi-list-ol"></i> Listado General de Movimientos
        </h2>
     
    </div>
    <div class="card shadow-sm">
        <div class="card-header bg-light">
            <h5 class="mb-0">Todos los movimientos registrados en el sistema</h5>
        </div>
        <c:if test="${not empty mensajeError}">
			<div class="alert alert-danger" role="alert">${mensajeError}</div>
		</c:if>
		<c:if test="${not empty mensajeExito}">
			<div class="alert alert-danger" role="alert">${mensajeExito}</div>
		</c:if>
        <div class="card-body">
            <div class="table-responsive">
           
                <table id="tablaMovimientos" class="table table-striped table-hover align-middle" style="width:100%">
                    <thead>
                        <tr>
                            <th>ID Mov.</th>
                            <th>ID Cuenta</th>
                            <th>Fecha</th>
                            <th>Tipo Movimiento</th>
                            <th>Detalle</th>
                            <th class="text-end">Importe</th>
                            <th class="text-center no-sort">Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="movimiento" items="${listaMovimientos}">
                            <tr>
                                <td>${movimiento.id}</td>
                                <td>${movimiento.idCuenta}</td>
                                <td>
                                    <fmt:formatDate value="${movimiento.fecha}" pattern="dd/MM/yyyy HH:mm"/>
                                </td>
                                <td>
                                    <span class="badge" style="background-color: #${red}; color: black;">
                                        ${movimiento.tipoMovimiento.descripcion}
                                    </span>
                                </td>
                                <td>${movimiento.descripcion}</td>
                                
                         
                                <td class="text-end fw-bold ${movimiento.monto > 0 ? 'text-success' : 'text-danger'}">
                                    <c:if test="${movimiento.monto > 0}">+</c:if>
                                    <fmt:formatNumber value="${movimiento.monto}" type="currency" currencySymbol="$ "/>
                                </td>
                                
                                <td class="text-center">
                                    <a href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=editarMovimiento&id=${movimiento.id}" 
                                       class="btn btn-warning btn-sm" title="Editar Movimiento">
                                        <i class="bi bi-pencil-square"></i>
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>


<script src="https://code.jquery.com/jquery-3.7.1.js"></script>
<script src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>
<script src="https://cdn.datatables.net/2.0.7/js/dataTables.bootstrap5.js"></script>


<script>
$(document).ready(function() {
    $('#tablaMovimientos').DataTable({
     
        language: {
            "sProcessing":     "Procesando...",
            "sLengthMenu":     "Mostrar _MENU_ registros",
            "sZeroRecords":    "No se encontraron resultados",
            "sEmptyTable":     "Ningún dato disponible en esta tabla",
            "sInfo":           "Mostrando registros del _START_ al _END_ de un total de _TOTAL_ registros",
            "sInfoEmpty":      "Mostrando registros del 0 al 0 de un total de 0 registros",
            "sInfoFiltered":   "(filtrado de un total de _MAX_ registros)",
            "sInfoPostFix":    "",
            "sSearch":         "Buscar:",
            "sUrl":            "",
            "sInfoThousands":  ",",
            "sLoadingRecords": "Cargando...",
            "oPaginate": {
                "sFirst":    "Primero",
                "sLast":     "Último",
                "sNext":     "Siguiente",
                "sPrevious": "Anterior"
            },
            "oAria": {
                "sSortAscending":  ": Activar para ordenar la columna de manera ascendente",
                "sSortDescending": ": Activar para ordenar la columna de manera descendente"
            }
        },
      
        "columnDefs": [ {
            "targets": 'no-sort',
            "orderable": false
        } ]
    });
});
</script>

</body>
</html>