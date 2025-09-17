<div class="offcanvas-body d-md-flex flex-column p-3 h-100 overflow-y-auto">
  <h5 class="mb-3 text-primary">Panel de Administración</h5>

  <ul class="nav flex-column mb-4">
    
    <li class="nav-item dropdown">
      <a class="nav-link dropdown-toggle d-flex align-items-center gap-2" href="#" id="clientesDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
        <i class="bi bi-people"></i> Clientes
      </a>
      <ul class="dropdown-menu dropdown-menu-dark" aria-labelledby="clientesDropdown">
        <li>
          <a class="dropdown-item" href="${pageContext.request.contextPath}/GestorClienteServlet?accion=listarClientes">
            <i class="bi bi-list"></i> Listar
          </a>
        </li>
        <li>
          <a class="dropdown-item" href="${pageContext.request.contextPath}/GestorClienteServlet?accion=nuevoCliente">
            <i class="bi bi-plus-circle"></i> Nuevo
          </a>
        </li>
      </ul>
    </li>


    <li class="nav-item dropdown">
      <a class="nav-link dropdown-toggle d-flex align-items-center gap-2" href="#" id="cuentasDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
        <i class="bi bi-credit-card"></i> Cuentas
      </a>
      <ul class="dropdown-menu dropdown-menu-dark" aria-labelledby="cuentasDropdown">
        <li>
          <a class="dropdown-item" href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=listarCuentas">
            <i class="bi bi-list"></i> Listar
          </a>
        </li>
        <li>
          <a class="dropdown-item" href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=nuevaCuenta">
            <i class="bi bi-plus-circle"></i> Nueva
          </a>
        </li>
      </ul>
    </li>


    <li class="nav-item dropdown">
      <a class="nav-link dropdown-toggle d-flex align-items-center gap-2" href="#" id="prestamosDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
        <i class="bi bi-cash-coin"></i> Préstamos
      </a>
      <ul class="dropdown-menu dropdown-menu-dark" aria-labelledby="prestamosDropdown">
        <li>
          <a class="dropdown-item" href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=listarPrestamos">
            <i class="bi bi-list"></i> Listar
          </a>
        </li>
      </ul>
    </li>


    <li class="nav-item">
      <a class="nav-link d-flex align-items-center gap-2" href="${pageContext.request.contextPath}/GestorCuentaServlet?accion=listarMovimientos">
        <i class="bi bi-graph-up"></i> Movimientos
      </a>
    </li>
    
    <li class="nav-item">
      <a class="nav-link d-flex align-items-center gap-2" href="${pageContext.request.contextPath}/GestorMovimientoServlet?accion=Reportes">
        <i class="bi-bar-chart-line-fill"></i> Reportes
      </a>
    </li>

  </ul>

  <hr>
</div>