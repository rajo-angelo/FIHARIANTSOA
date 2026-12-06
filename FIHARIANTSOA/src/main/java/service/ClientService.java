package service;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.ClientDao;
import exception.ClientException;
import exception.CommandeException;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;
import model.Client;
import model.Commande;

public class ClientService {
	private final ClientDao  clientdao = new ClientDao();
	public ArrayList<Client> liste() throws SQLException, ClientException{
		return clientdao.tousClients();
	}
	
	public ArrayList<Client> listeAvecCommande() throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		return clientdao.tousClientsAvecCommande();
	}
	
	public Client trouverAvecCommande(Client client) throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException {
		return clientdao.trouverAvecCommande(client);
	}
	
	public ArrayList<Client> listeClientNonPaye() throws SQLException, ClientException, LigneCommandeException, ProduitException, TypeProduitException, CommandeException{
		Commande commande = new Commande();
		commande.setStatutPaiement("non_paye");
		return clientdao.rechercherAvecCommande(commande);
	}
	
	public ArrayList<Client> listeClientPayee() throws SQLException, ClientException, CommandeException, LigneCommandeException, ProduitException, TypeProduitException{
		Commande commande = new Commande();
		commande.setStatutPaiement("payée");
		return clientdao.rechercherAvecCommande(commande);
	}
	
	public ArrayList<Client> listeClientPartiellement() throws SQLException, ClientException, CommandeException, LigneCommandeException, ProduitException, TypeProduitException{
		Commande commande = new Commande();
		commande.setStatutPaiement("partiellement");
		return clientdao.rechercherAvecCommande(commande);
	}
	
}
