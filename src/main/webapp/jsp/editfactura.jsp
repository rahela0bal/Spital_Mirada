<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!doctype html>
<html lang="ro">
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title>Editeaza Factura</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0, user-scalable=yes" />
    <meta name="color-scheme" content="light dark" />
    <meta name="theme-color" content="#007bff" media="(prefers-color-scheme: light)" />
    <meta name="theme-color" content="#1a1a1a" media="(prefers-color-scheme: dark)" />
    <meta name="supported-color-schemes" content="light dark" />
    <link rel="preload" href="${pageContext.request.contextPath}/dist/css/adminlte.css" as="style" />
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/@fontsource/source-sans-3@5.0.12/index.css" crossorigin="anonymous" media="print" onload="this.media='all'" />
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/overlayscrollbars@2.11.0/styles/overlayscrollbars.min.css" crossorigin="anonymous" />
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css" crossorigin="anonymous" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/dist/css/adminlte.css" />
  </head>
  <body class="layout-fixed sidebar-expand-lg sidebar-open bg-body-tertiary">
    <div class="app-wrapper">
      <aside class="app-sidebar bg-body-secondary shadow" data-bs-theme="dark">
        <div class="sidebar-brand">
          <a href="${pageContext.request.contextPath}/" class="brand-link">
            <span class="brand-text fw-light">Spital</span>
          </a>
        </div>
        <div class="sidebar-wrapper">
          <nav class="mt-2">
            <ul class="nav sidebar-menu flex-column" data-lte-toggle="treeview" role="navigation" aria-label="Main navigation" data-accordion="false" id="navigation">
              <li class="nav-item menu-open">
                <ul class="nav nav-treeview">
  <li class="nav-item">
    <a href="${pageContext.request.contextPath}/pacienti" class="nav-link">
      <i class="nav-icon bi bi-person-fill"></i>
      <p>Pacienti</p>
    </a>
  </li>
  <li class="nav-item">
    <a href="${pageContext.request.contextPath}/facturi" class="nav-link active">
      <i class="nav-icon bi bi-receipt"></i>
      <p>Facturi</p>
    </a>
  </li>
  <li class="nav-item">
    <a href="${pageContext.request.contextPath}/inventare" class="nav-link">
      <i class="nav-icon bi bi-box-seam"></i>
      <p>Inventar</p>
    </a>
  </li>
</ul>
              </li>
            </ul>
          </nav>
        </div>
      </aside>
      <main class="app-main">
        <div class="app-content-header">
          <div class="container-fluid">
            <div class="row">
              <div class="col-sm-6"><h3 class="mb-0">Editeaza Factura</h3></div>
              <div class="col-sm-6">
                <ol class="breadcrumb float-sm-end">
                  <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/facturi">Facturi</a></li>
                  <li class="breadcrumb-item active" aria-current="page">Editeaza</li>
                </ol>
              </div>
            </div>
          </div>
        </div>
        <div class="app-content">
          <div class="container-fluid">
            <div class="row g-4">
              <div class="col-md-6">
                <div class="card card-primary card-outline mb-4">
                  <div class="card-header">
                    <div class="card-title">Modifica Detalii Factura</div>
                  </div>
                  <form:form method="post" action="${pageContext.request.contextPath}/factura/edit" modelAttribute="factura">
                    <div class="card-body">
                      <div class="mb-3">
                        <label class="form-label" for="facturaId">ID Factura</label>
                        <form:input path="facturaId" id="facturaId" cssClass="form-control" readonly="true" />
                      </div>
                      <div class="mb-3">
                        <label class="form-label" for="pacientId">ID Pacient</label>
                        <form:input path="pacientId" id="pacientId" cssClass="form-control" />
                      </div>
                      <div class="mb-3">
                        <label class="form-label" for="facturaData">Data Factura</label>
                        <form:input path="facturaData" id="facturaData" type="date" cssClass="form-control" />
                      </div>
                      <div class="mb-3">
                        <label class="form-label" for="cost">Cost (RON)</label>
                        <form:input path="cost" id="cost" cssClass="form-control" />
                      </div>
                      <div class="mb-3">
                        <label class="form-label" for="metodaPlata">Metoda Plata</label>
                        <form:select path="metodaPlata" id="metodaPlata" cssClass="form-control">
                          <form:option value="Cash">Cash</form:option>
                          <form:option value="Credit Card">Credit Card</form:option>
                          <form:option value="Insurance">Insurance</form:option>
                        </form:select>
                      </div>
                      <div class="mb-3">
                        <label class="form-label" for="facturaStatus">Status</label>
                        <form:select path="facturaStatus" id="facturaStatus" cssClass="form-control">
                          <form:option value="Paid">Paid</form:option>
                          <form:option value="Pending">Pending</form:option>
                          <form:option value="Failed">Failed</form:option>
                        </form:select>
                      </div>
                    </div>
                    <div class="card-footer">
                      <button type="submit" class="btn btn-primary">Salveaza Modificarile</button>
                      <a href="${pageContext.request.contextPath}/facturi" class="btn float-end">Anuleaza</a>
                    </div>
                  </form:form>
                </div>
              </div>
            </div>
          </div>
        </div>
      </main>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/overlayscrollbars@2.11.0/browser/overlayscrollbars.browser.es6.min.js" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.min.js" crossorigin="anonymous"></script>
    <script src="${pageContext.request.contextPath}/dist/js/adminlte.js"></script>
    <script>
      const SELECTOR_SIDEBAR_WRAPPER = '.sidebar-wrapper';
      const Default = { scrollbarTheme: 'os-theme-light', scrollbarAutoHide: 'leave', scrollbarClickScroll: true };
      document.addEventListener('DOMContentLoaded', function () {
        const sidebarWrapper = document.querySelector(SELECTOR_SIDEBAR_WRAPPER);
        if (sidebarWrapper && OverlayScrollbarsGlobal?.OverlayScrollbars !== undefined) {
          OverlayScrollbarsGlobal.OverlayScrollbars(sidebarWrapper, { scrollbars: { theme: Default.scrollbarTheme, autoHide: Default.scrollbarAutoHide, clickScroll: Default.scrollbarClickScroll } });
        }
      });
    </script>
  </body>
</html>