<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home Cliente</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/header.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/sidebar.css">
</head>
<body>

    <div class="custom-header">
        <%@ include file="/includes/headerC.jsp" %>
        
    </div>

    <div class="container-fluid">
        <div class="row">

            <div class="col-2 sidebar">
                <%@ include file="/includes/ClienteSidebar.jsp" %>
            </div>


            <div class="col-10 container">
                <jsp:include page="${contenido}" />
            </div>
        </div>
    </div>


    <%@ include file="/includes/footer.jsp" %>
</body>
</html>
