package service;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.TypeProduitDao;
import exception.TypeProduitException;
import model.TypeProduit;

public class TypeProduitService {

	private final TypeProduitDao typeproduitdao = new TypeProduitDao();
	
	public ArrayList<TypeProduit> liste() throws TypeProduitException, SQLException{
		return typeproduitdao.tousTypeProduit();
	}
	
	public TypeProduit recherche(TypeProduit typeproduit) throws TypeProduitException, SQLException {
		
		return typeproduitdao.rechercher(typeproduit);
	}
	
	public void creer(TypeProduit typeproduit) throws SQLException {
		typeproduitdao.ajouter(typeproduit);
	}
	
	public void mis_a_jours(TypeProduit typeproduit) throws SQLException {
		typeproduitdao.modifier(typeproduit);
	}
}
