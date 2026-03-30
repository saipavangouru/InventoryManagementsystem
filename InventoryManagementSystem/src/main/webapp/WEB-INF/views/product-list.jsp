<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Products</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-4">

    <div class="d-flex justify-content-between mb-3">
        <h2>Product Management</h2>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Logout</a>
    </div>

    <div class="mb-3">
        <a href="${pageContext.request.contextPath}/products/add" class="btn btn-success">+ Add Product</a>
    </div>

    <!-- Search -->
    <form class="row mb-3" action="${pageContext.request.contextPath}/products/search">
        <div class="col-md-4">
            <input type="text" name="keyword" class="form-control" placeholder="Search product...">
        </div>
        <div class="col-md-2">
            <button class="btn btn-primary">Search</button>
        </div>
    </form>

    <!-- Table -->
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>Name</th>
                <th>Qty</th>
                <th>Price</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="p" items="${products}">
                <tr>
                    <td>${p.name}</td>
                    <td>${p.quantity}</td>
                    <td>₹${p.price}</td>

                    <td>
                        <c:if test="${p.quantity < 5}">
                            <span class="badge bg-danger">Low Stock</span>
                        </c:if>
                        <c:if test="${p.quantity >= 5}">
                            <span class="badge bg-success">Available</span>
                        </c:if>
                    </td>

                    <td>
                        <a href="${pageContext.request.contextPath}/products/edit/${p.id}" class="btn btn-warning btn-sm">Edit</a>

                        <c:if test="${sessionScope.user.role == 'ADMIN'}">
                            <a href="${pageContext.request.contextPath}/products/delete/${p.id}" 
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Are you sure?')">Delete</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</div>

</body>
</html>