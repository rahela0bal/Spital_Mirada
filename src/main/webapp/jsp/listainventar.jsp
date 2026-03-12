<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page session="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!doctype html>
<html lang="ro">
  <head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title>Lista Inventar</title>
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
                    <a href="${pageContext.request.contextPath}/facturi" class="nav-link">
                      <i class="nav-icon bi bi-receipt"></i>
                      <p>Facturi</p>
                    </a>
                  </li>
                  <li class="nav-item">
                    <a href="${pageContext.request.contextPath}/inventare" class="nav-link active">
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
              <div class="col-sm-6"><h3 class="mb-0">Lista Inventar</h3></div>
              <div class="col-sm-6">
                <ol class="breadcrumb float-sm-end">
                  <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/">Acasa</a></li>
                  <li class="breadcrumb-item active" aria-current="page">Lista Inventar</li>
                </ol>
              </div>
            </div>
          </div>
        </div>
        <div class="app-content">
          <div class="container-fluid">
            <div class="row">
              <div class="col-md-12">
                <div class="card mb-4">
                  <div class="card-body">
                    <table class="table table-bordered">
                      <thead>
                        <tr>
                          <th style="width: 50px">ID</th>
                          <th>Nume</th>
                          <th>Categorie</th>
                          <th>Cantitate</th>
                          <th>Prag Minim</th>
                          <th colspan="3" style="text-align: center">Actiuni</th>
                        </tr>
                      </thead>
                      <tbody>
                        <c:forEach var="i" items="${listaInventar}">
                          <tr>
                            <td><c:out value="${i.id}" /></td>
                            <td><c:out value="${i.nume}" /></td>
                            <td><c:out value="${i.categorie}" /></td>
                            <td><c:out value="${i.cantitate}" /></td>
                            <td><c:out value="${i.pragMinim}" /></td>
                            <td><a href="${pageContext.request.contextPath}/inventar?id=${i.id}">Detalii</a></td>
                            <td><a href="${pageContext.request.contextPath}/inventar/edit?id=${i.id}">Editeaza</a></td>
                            <td><a href="${pageContext.request.contextPath}/inventar/delete?id=${i.id}" onclick="return confirm('Sigur vrei sa stergi acest articol?');">Sterge</a></td>
                          </tr>
                        </c:forEach>
                      </tbody>
                    </table>
                    <c:if test="${empty listaInventar}">
                      <p class="text-muted">Nu exista articole in inventar.</p>
                    </c:if>
                  </div>
                </div>
              </div>
            </div>
            <div class="row">
              <div>
                <a href="${pageContext.request.contextPath}/inventar/create" class="btn btn-sm btn-primary float-start">Adauga Articol Nou</a>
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