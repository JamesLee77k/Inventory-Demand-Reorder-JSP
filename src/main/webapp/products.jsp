<%@ page import="java.util.List" %>
<%@ page import="com.inventory.model.Product" %>
<!DOCTYPE html>
<html>
<head>
<title>Inventory Management</title>
<style>
body{font-family:Arial;background:#f1f5f9;margin:0;color:#1e293b}
header{background:#172554;color:white;padding:25px;text-align:center}
.container{max-width:1100px;margin:30px auto;padding:15px}
.card{background:white;padding:25px;border-radius:12px;margin-bottom:25px;box-shadow:0 3px 10px #ddd}
input{padding:12px;margin:7px;border:1px solid #ccc;border-radius:6px}
button{background:#2563eb;color:white;padding:12px 22px;border:0;border-radius:6px;cursor:pointer}
table{width:100%;border-collapse:collapse}
th,td{padding:13px;border-bottom:1px solid #ddd;text-align:left}
th{background:#1e40af;color:white}
.low{color:#dc2626;font-weight:bold}
.good{color:green;font-weight:bold}
</style>
</head>
<body>
<header>
<h1>Inventory Demand & Reorder Management</h1>
<p>Smart Inventory Monitoring System</p>
</header>

<div class="container">
<div class="card">
<h2>Add New Product</h2>
<form action="products" method="post">
<input name="productName" placeholder="Product Name" required>
<input name="category" placeholder="Category" required>
<input type="number" name="quantity" placeholder="Quantity" min="0" required>
<input type="number" name="reorderLevel" placeholder="Reorder Level" min="0" required>
<input type="number" step="0.01" name="unitPrice" placeholder="Unit Price" min="0" required>
<button type="submit">Add Product</button>
</form>
</div>

<div class="card">
<h2>Product Inventory</h2>
<table>
<tr>
<th>ID</th><th>Product</th><th>Category</th>
<th>Quantity</th><th>Reorder Level</th>
<th>Unit Price</th><th>Status</th>
</tr>
<%
List<Product> products =
    (List<Product>) request.getAttribute("products");
if(products != null) {
    for(Product p : products) {
        boolean low = p.getQuantity() <= p.getReorderLevel();
%>
<tr>
<td><%=p.getProductId()%></td>
<td><%=p.getProductName()%></td>
<td><%=p.getCategory()%></td>
<td><%=p.getQuantity()%></td>
<td><%=p.getReorderLevel()%></td>
<td><%=p.getUnitPrice()%></td>
<td class="<%=low ? "low" : "good"%>">
<%=low ? "LOW STOCK" : "AVAILABLE"%>
</td>
</tr>
<%
    }
}
%>
</table>
</div>
</div>
</body>
</html>
