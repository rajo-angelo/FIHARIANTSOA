package service;

import java.sql.SQLException;

import dao.LigneCommandeDao;
import exception.LigneCommandeException;
import exception.ProduitException;
import exception.TypeProduitException;
import model.LigneCommande;

public class LigneCommandeService {

	private final LigneCommandeDao lignecommandedao = new LigneCommandeDao();
	
	public void creer(LigneCommande lignecommande, int id_commande) throws LigneCommandeException, SQLException, ProduitException, TypeProduitException {
		lignecommandedao.ajoute(lignecommande, id_commande);
	}
	
}
