<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>REGISTE COMMANDE</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/commande/ajouter" method="post">
		<p><c:out value="${message }"></c:out></p>
		<select name="id_client">
	       <c:forEach var="c" items="${listeClient}">
	            <option value='<c:out value="${c.getId()}" />' <c:out value="${ id_client == c.getId()?'selected':'' }"></c:out> > <c:out value="${c.getNom()}"/>  </option>
	        </c:forEach>
	    </select>	<br>
	    <hr>
	    	<input type="checkbox" name="nouveau_client">
		    <label for="nom">Nom</label>
			<input type="text" name="nom" id="nom" value='<c:out value="${client.getNom() }"></c:out>'>
			<label for="telephone">Telephone</label>
			<input type="text" name="telephone" id="telephone" value='<c:out value="${client.getTelephone() }"></c:out>'>
			<label for="adresse">Adresse</label>
			<input type="text" name="adresse" id="adresse" value='<c:out value="${client.getAdresse() }"></c:out>'>
	    <hr>
	    
	    <select name="produit">
	       <c:forEach var="p" items="${listeProduit}">
	            <option value='<c:out value="${p.getId()}" />' <c:out value="${ produit == p.getId()?'selected':'' }"></c:out> > <c:out value="${p.getReference()}"/>  </option>
	        </c:forEach>
	    </select>	<br>	
		<label for="quantite">Quantite</label>
		<input type="text" name="quantite" id="quantite" value='<c:out value="${quantite }"></c:out>'>
		
		<hr>
			<label for="montant_payee">Mode de paiement</label>
			<input type="text" name="montant_payee" id="montant_payee" value='<c:out value="${commande.getMontantPayee() }"></c:out>'>	
			<label for="mode">Mode de paiement</label>
			<input type="text" name="mode" id="mode" value='<c:out value="${commande.getModePaiement() }"></c:out>'>
			<select name="statut">
				<option value="livrée">livrée </option>
				<option value="expédiée">expédiée</option>
				<option value="confirmée">confirmée</option>
				<option value="en_attente">En attente</option>
			</select>	
		
		<button>Enregistre</button>
			</form>
</body>
</html>