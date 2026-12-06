<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Client - liste</title>
</head>
<body>
	<p><c:out value="${message} "></c:out> </p>
	<hr>
	<h3>Liste tous le client</h3>
	<table>
		<tr>
			<th>Nom</th>
			<th>Telaphone</th>
			<th>Adresse</th>
			<th>Action</th>
		</tr>
		<c:forEach var="client" items="${tousClient }">
			<tr> 
				<td> <c:out value="${ client.getNom()}"></c:out> </td>
				<td> <c:out value="${ client.getTelephone()}"></c:out> </td>
				<td> <c:out value="${ client.getAdresse()}"></c:out> </td>
				<td> <a href="${pageContext.request.contextPath}/client/voircommande/${client.getId()}">voir commande</a></td>
			 </tr>
		</c:forEach>
	</table>
	
	<hr>
	<h3>Client n'est pas rembourser tous le commande</h3>
	<table>
		<tr>
			<th>Nom</th>
			<th>Telaphone</th>
			<th>Adresse</th>
			<th>Montant payée</th>
			<th>Montant total</th>
			<th>Action</th>
		</tr>
		<c:forEach var="client" items="${clientNonPaye }">
			<tr> 
				<td> <c:out value="${ client.getNom()}"></c:out> </td>
				<td> <c:out value="${ client.getTelephone()}"></c:out> </td>
				<td> <c:out value="${ client.getAdresse()}"></c:out> </td>
				<td> <c:out value="${ client.MontantPaye()}"></c:out> </td>
				<td> <c:out value="${ client.MontantTotal()}"></c:out> </td>
				<td> <a href="${pageContext.request.contextPath}/client/voircommande/${client.getId()}">voir commande</a></td>
			 </tr>
		</c:forEach>
	</table>
	
		<hr>
	<h3>Client partiellement  rembourse des commandes</h3>
	<table>
		<tr>
			<th>Nom</th>
			<th>Telaphone</th>
			<th>Adresse</th>
			<th>Montant payée</th>
			<th>Montant total</th>
			<th>Action</th>
		</tr>
		<c:forEach var="client" items="${clientPartiellementPaye }">
			<tr> 
				<td> <c:out value="${ client.getNom()}"></c:out> </td>
				<td> <c:out value="${ client.getTelephone()}"></c:out> </td>
				<td> <c:out value="${ client.getAdresse()}"></c:out> </td>
				<td> <c:out value="${ client.MontantPaye()}"></c:out> </td>
				<td> <c:out value="${ client.MontantTotal()}"></c:out> </td>
				<td> <a href="${pageContext.request.contextPath}/client/voircommande/${client.getId()}">voir commande</a></td>
			 </tr>
		</c:forEach>
	</table>
</body>
</html>