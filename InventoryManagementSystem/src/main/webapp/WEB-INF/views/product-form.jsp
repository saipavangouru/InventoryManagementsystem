<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Form</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card p-4">
        <h3>${product.id == 0 ? "Add Product" : "Edit Product"}</h3>

        <form action="${pageContext.request.contextPath}/products/${product.id == 0 ? 'save' : 'update'}" method="post">

            <input type="hidden" name="id" value="${product.id}" />

            <div class="mb-3">
                <label>Name</label>
                <input type="text" name="name" value="${product.name}" class="form-control" required/>
            </div>

            <div class="mb-3">
                <label>Quantity</label>
                <input type="number" name="quantity" value="${product.quantity}" class="form-control" required/>
            </div>

            <div class="mb-3">
                <label>Price</label>
                <input type="text" name="price" value="${product.price}" class="form-control" required/>
            </div>

            <button class="btn btn-primary">Submit</button>
            <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Back</a>

        </form>
    </div>

</div>

</body>
</html>