package service;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.ClientDao;
import dao.CommandeDao;
import dao.ProduitDao;
import exception.ClientException;
import exception.CommandeException;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;
import model.Client;
import model.Commande;
import model.LigneCommande;
import model.Produit;

public class CommandeService {
	
	private final CommandeDao commandedao = new CommandeDao();
	private final ProduitDao produitdao = new ProduitDao();
	private final ClientDao clientdao = new ClientDao();
	private final ProduitService produitservice = new ProduitService();
	private final LigneCommandeService lignecommandeservice = new LigneCommandeService();
	
	public ArrayList<Commande> listeCommandes() throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		Commande commande = new Commande();
		commande.setClient(clientdao.trouverParId(5));
		return commandedao.tousCommande();
	}
	
	public ArrayList<Commande> recherche(Client client) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		Commande commande = new Commande();
		commande.setClient(clientdao.trouverParId(client.getId()));
		return commandedao.recherche(commande);
	}
	
	public ArrayList<Commande> recherche(String value, String filtre) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		Commande commande = new Commande();
		
		if( value==null || value.isBlank()) {
			return listeCommandes();
		}
		
		if(filtre.equals("client")) {					
			Client client = new Client();
			client.setNom(value);			
			ArrayList<Client> clients = clientdao.rechercher(client);
			
			if(clients == null || clients.isEmpty()) return null;
			
			ArrayList<Commande> listecommande = new ArrayList<>();
			for(Client cl : clients) {
				Commande cm = new Commande();
				cm.setClient(cl);
				ArrayList<Commande> lcm = commandedao.recherche(cm);
				if(lcm ==null || lcm.isEmpty()) continue;
				listecommande.addAll(lcm);
			}
			
			return listecommande;
		}

		switch (filtre) {		

			
		case "montant":
			commande.setMontantTotal(Double.parseDouble(value));
			System.out.println("Montant "+ commande.getMontantTotal());
			break;
			
		case "statut":
			commande.setStatut(value);
			System.out.println("Status"+ commande.getStatut());
			break;
			
		case "mode_paiement":
			commande.setModePaiment(value);
			System.out.println("Mode paiement " + commande.getModePaiement());
			break;
			
		case "date_livraison":
			commande.setDateLivraison(value);
			System.out.println("Livraison"+ commande.getDateLivraison());
			break;
		case "date_commande":
			commande.setDateCommande(value);
			System.out.println("Date commande"+ commande.getDateCommande());
			break;
		}
		
		return commandedao.recherche(commande);
	}
	
	public String commander(Commande commande, Client client, ArrayList<LigneCommande> lignesCommande) throws SQLException, ProduitException, TypeProduitException, LigneCommandeException, CommandeException, ClientException {
		Double montant_total = 0.0;
		String message = null;
		for(LigneCommande lignecommande : lignesCommande) {
			Produit produit = produitdao.trouverParId(lignecommande.getProduit().getId());
			if(produit==null) {
				message = "Aucun produit sur le 3 em produit!";
				break;
			}
			
			if(produit.getStock()<lignecommande.getProduit().getStock()) {
				message = "Le stock de "+produit.getTypeProduit().getLibelle()+" " + produit.getReference() + "est insiffusant";
			}
			
			lignecommande.setPrix(produit.getPrix()*lignecommande.getQuantite());
			produit.setStock(produit.getStock()-lignecommande.getQuantite());
			lignecommande.setProduit(produit);
			montant_total += lignecommande.getPrix();	
		}
		
		if(commande.getStatut().equals("livrée")) commande.setDateLivraison((java.time.LocalDateTime.now()).toString());
		
		commande.setMontantTotal(montant_total);
		double montant = commande.getMontantPayee();
		if(montant == 0) commande.setModePaiment("non_payee");
		commande.setMontantPayee(0);
		if(montant > 0) commande.payer(montant);
		commande.setDateCommande((java.time.LocalDateTime.now()).toString());		
		commande.setClient(client);
		commande.setLigneCommande(lignesCommande);
		commandedao.ajouter(commande);
			
		return message;
	}
	
	public double MontantDuJours(String date) throws CommandeException, SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException {
		double total = 0;
		Commande commande = new Commande();
		commande.setDateCommande(date);
		ArrayList<Commande> commandes =  commandedao.recherche(commande);
		for(Commande c : commandes) {
			total = c.getMontantTotal();
		}	
		return total;
	}
	
	
	
	public Commande trouver(Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException {
		return commandedao.trouver(commande);
	}
	
	public void Payer(Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException {
		Commande c = commandedao.trouverParId(commande.getId());
		if(c == null ) return;
		c.payer(commande.getMontantPayee());
		c.setModePaiment(commande.getModePaiement());
		commandedao.modifier(c);
	}
	
	public void Livrer(Commande commande) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException {
		Commande c = commandedao.trouverParId(commande.getId());
		if(c != null) {
			if(c.getStatut().equals("livrée")) return;
			commande.setStatut("livrée");
			commande.setDateLivraison((java.time.LocalDateTime.now()).toString());
			commandedao.modifier(commande);
		}

	}
	
}
