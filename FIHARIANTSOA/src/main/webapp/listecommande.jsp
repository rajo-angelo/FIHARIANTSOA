<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Commande - liste </title>
</head>
<body>
	<p> <c:out value="${message}"></c:out> </p>
	<a href="${pageContext.request.contextPath }/client/">Liste Client</a>
	<a href="${pageContext.request.contextPath }/commande/registe">Enregistrer un commande</a>
	<form action="${pageContext.request.contextPath}/commande/recherche" method="post">
	<label for="filtre">Filtre</label>
	<select name="filtre" id="filtre">
		<option value="client" <c:out value="${filtre=='client'?'selected':'' }"></c:out> >Client</option>
		<option value="montant" <c:out value="${filtre=='montant'?'selected':'' }"></c:out> >Montant</option>
		<option value="date_livraison" <c:out value="${filtre=='date_livraison'?'selected':'' }"></c:out> >Date de livraison</option>
		<option value="date_commande" <c:out value="${filtre=='date_commande'?'selected':'' }"></c:out> >Date de Commande</option>
		<option value="mode_paiement" <c:out value="${filtre=='mode_paiement'?'selected':'' }"></c:out> >Mode paiment</option>
		<option value="statut" <c:out value="${filtre=='statut'?'selected':'' }"></c:out>>Statut</option>	
	</select>
	<input name="valRecherche" value='<c:out value="${valRecherche }"></c:out>' placeholder="Saisissez votre recherche..." ><a href="${pageContext.request.contextPath}/commande/liste">X</a><button>Recherche</button>
	</form>
	
	<p><c:out value="${message }"></c:out> </p>
	<table>
		<tr>
			<th>ID</th>
			<th>Client</th>
			<th>Date de commande</th>
			<th>Montant total</th>
			<th>Statut</th>
			<th>Mode de paiement</th>
			<th>Date de Livraison</th>
			<th>Action</th>
		</tr>
		<c:forEach var="c" items="${listecommandes}">
		<tr>
			<td><c:out value="${c.getId() }"></c:out> </td>
			<td><c:out value="${c.getClient().getNom() }"></c:out> </td>
			<td><c:out value="${c.getDateCommande() }"></c:out> </td>
			<td><c:out value="${c.getMontantTotal() }"></c:out> </td>
			<td><c:out value="${c.getStatut() }"></c:out> </td>
			<td><c:out value="${c.getModePaiement() }"></c:out> </td>
			<td><c:out value="${c.getDateLivraison() }"></c:out> </td>
			<td>
				<a href="${pageContext.request.contextPath}/commande/detail/${c.getId()}">Detail</a>
				<a href="${pageContext.request.contextPath}/parcoursniveau/supprimer/${c.getId()}">Supprimer</a>
			</td>
		</tr>
		
		</c:forEach>
	</table>
</body>
</html>	
		
		