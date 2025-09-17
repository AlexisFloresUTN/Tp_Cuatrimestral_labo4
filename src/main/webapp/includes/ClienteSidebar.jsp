<div class="offcanvas-body d-md-flex flex-column p-3 h-100 overflow-y-auto">
  <h5 class="mb-3 text-primary">Panel del Cliente</h5>

  <ul class="nav flex-column mb-4">
    
    <li class="nav-item">
      <a class="nav-link d-flex align-items-center gap-2" href="${pageContext.request.contextPath}/GestorClienteServlet?accion=listarMovimientosPorCliente">
        <i class="bi bi-clock-history"></i> Ver movimientos
      </a>
    </li>

    <li class="nav-item">
      <a class="nav-link d-flex align-items-center gap-2" href="${pageContext.request.contextPath}/GestorTransferenciaServlet?accion=iniciar">
        <i class="bi bi-arrow-left-right"></i> Transferencias
      </a>
    </li>

    <li class="nav-item">
      <a class="nav-link d-flex align-items-center gap-2" href="${pageContext.request.contextPath}/GestorPrestamoServlet?accion=formulariopedirPrestamo">
        <i class="bi bi-cash-coin"></i> Pedir préstamo
      </a>
    </li>

    <li class="nav-item">
      <a class="nav-link d-flex align-items-center gap-2" href="${pageContext.request.contextPath}/GestorPrestamoServlet?accion=listarPrestamosDeCliente">
        <i class="bi bi-wallet2"></i> Mis Prestamos
      </a>
    </li>

    <li class="nav-item">
      <a class="nav-link d-flex align-items-center gap-2" href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=listarCuentasPorId">
        <i class="bi bi-person-circle"></i> Mis Cuentas
      </a>
    </li>

  </ul>

  <hr>
</div>
