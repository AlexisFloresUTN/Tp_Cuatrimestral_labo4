<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
 	 
 	  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/header.css">
 	  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/sidebar.css">


<title>Home</title>
</head>


<body>

	<div class="custom-header"> 
		 <%@ include file="/includes/header.jsp" %>
	</div>
   

    <div class="container-fluid">
        <div class="row">
        
        
            <div class="col-2 sidebar">
                <%@ include file="/includes/AdminSidebar.jsp" %>
            </div>
            
            
            <div class="col-10 container">
                <jsp:include page="${contenido}" />
            </div>
        </div>
    </div>

    <%@ include file="/includes/footer.jsp" %>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>


</html>