<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.bidsphere.model.Category"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>categories page]</title>
</head>
<body>
	<section class="category-section py-5" id="categories">

		<div class="container">

			<h2 class="text-center mb-4">Browse by Category</h2>

			<div class="row row-cols-2 row-cols-md-3 row-cols-lg-5 g-4">

				<%
				List<Category> list = (List<Category>) request.getAttribute("categories");

				if (list != null && !list.isEmpty()) {

					for (Category c : list) {

						String name = c.getCategoryName().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
				%>

				<div class="col">

					<div class="category-box text-center p-4">

						<h5 class="mb-0">
							<%=name%>
						</h5>

					</div>

				</div>

				<%
				}

				} else {
				%>

				<p class="text-center w-100">No categories available</p>

				<%
				}
				%>

			</div>

		</div>

	</section>
</body>
</html>