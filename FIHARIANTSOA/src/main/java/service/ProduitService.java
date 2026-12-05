package service;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.ProduitDao;
import exception.ProduitException;
import exception.TypeProduitException;
import model.Produit;

public class ProduitService {

	private final ProduitDao produitdao = new ProduitDao();
	
	public ArrayList<Produit> liste() throws SQLException, ProduitException, TypeProduitException{
		return produitdao.tousProduit();
	}
	
	public void modifier(Produit produit) throws SQLException, ProduitException, TypeProduitException {
		produitdao.modifier(produit);
	}
}
