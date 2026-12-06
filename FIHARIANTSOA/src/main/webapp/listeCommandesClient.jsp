<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detail - commande</title>
</head>
<body>
	<a href="${pageContext.request.contextPath }/commande/liste">Revenir a la liste</a>
	<hr>
	<h3>Client</h3>
	<p>Client : <c:out value="${client.getNom()}"></c:out> </p>
	<p>Telephone : <c:out value="${client.getTelephone()}"></c:out> </p>
	<p>Adresse : <c:out value="${client.getAdresse()}"></c:out> </p>
	
	<c:forEach var="commande" items="${client.getCommandes()}">
	<br><hr><br>
	<h3>Commande</h3>
	<p>Date de commande : <c:out value="${commande.getDateCommande() }"></c:out> </p>
	<p>Statut Livraison : <c:out value="${commande.getStatut() }"></c:out> </p> 
	<p>Statut Livraison : <c:out value="${commande.getDateLivraison() }"></c:out> </p>
	<a href="${pageContext.request.contextPath }/commande/livrer/${commande.getId()}">Livrer</a>
	<p>Montant total : <c:out value="${commande.getMontantTotal() }"></c:out> </p> 
	<p>Statut Paiement: <c:out value="${commande.getStatutPaiement() }"></c:out> </p>
	<p>Montant Paye : <c:out value="${commande.getMontantPayee() }"></c:out> </p>
	<p>Mode  Paiement : <c:out value="${commande.getModePaiement() }"></c:out> </p>
	<table>
	<tr>
		<th>Type</th>
		<th>Produit</th>
		<th>Prix Unitaire</th>
		<th>Quantite</th>
		<th>Prix total</th>
	</tr>
		<c:forEach var="lc" items="${commande.getLignesCommande() }">
			<tr>
				<td> <c:out value="${lc.getProduit().getTypeProduit().getLibelle() }"></c:out> </td>
				<td> <c:out value="${lc.getProduit().getReference() }"></c:out> </td>
				<td> <c:out value="${lc.getProduit().getPrix() }"></c:out> </td>
				<td> <c:out value="${lc.getQuantite() }"></c:out> </td>
				<td> <c:out value="${lc.getQuantite()*lc.getProduit().getPrix() }"></c:out> </td>
			</tr>
		</c:forEach>
	</table>
	</c:forEach>

</body>
</html>