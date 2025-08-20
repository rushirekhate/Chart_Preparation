<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
   <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
 <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Bootstrap demo</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
  </head>
<body>
<div class="container">
<h1 class="pb-3 pt-3"> Report Application </h1>
<form:form action="search" modelAttribute="search" method="POST">

<table>
<tr>
<td>Plan Name : </td>
<td> <form:select path="planName">
			
			<form:option value=""> -Select-</form:option>
			<form:options items="${names}"/>

	</form:select></td>

<td>Plan Status : </td>
<td> <form:select path="planStatus">
			
			<form:option value=""> -Select-</form:option>
			<form:options items="${status}"/>

	</form:select></td>


<td>Gender : </td>
<td> 
<form:select path="genger">
			
			<form:option value=""> -Select-</form:option>
			<form:option value="Male"> Male</form:option>
			<form:option value="Female"> Female</form:option>

	</form:select>
</td>
</tr>

<tr>
<td>Start Date : </td>
<td> <form:input type="date" path="planStatDate" /></td>

<td>End Date : </td>
<td> <form:input type="date" path="planEndDate" /></td>
</tr>

<tr>
<td><a href="/" class="btn btn-secondary">Reset </a></td>
<td><input type="submit" value="Search" class="btn btn-primary"/></td>
</tr>

</table>
</form:form>

<hr/>


<table class="table table-striped table-hover">
		<thead>
				<th> Sr.No </th>
				<th> Holder Name </th>
				<th> Plane Name</th>
				<th> Plane stasus</th>
				<th> Start Date</th>
				<th> End Date</th>
				<th> Benfit Amount</th>
				<th> Gendear</th>
				
		</thead>
		<tbody>
			<c:forEach items="${plans}" var="plan" varStatus="index">
			<tr>
			<td>${index.count}</td>
			<td>${plan.citizenName}</td>
			<td>${plan.planName}</td>
			<td>${plan.planStatus}</td>
			<td>${plan.planStatDate}</td>
			<td>${plan.planEndDate}</td>
			<td>${plan.benefitAmt}</td>
			<td>${plan.genger}</td>
			</tr>
			</c:forEach>
			<tr>
			<td colspan="8" style="text-align: center"><c:if test="${empty plans}">
			No Records Found
			</c:if></td>
			</tr>
		</tbody>
</table>

<hr/>


</div>

<p class="text-success">${msg}</p>

<div class="d-flex justify-content-start align-items-center gap-2">
    <span class="fw-bold">Export :</span>
    <a href="excel" class="btn btn-success btn-sm">Export to Excel</a>
    <a href="pdf" class="btn btn-danger btn-sm">Export to PDF</a>
</div>


 <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
  </body> 
</html>