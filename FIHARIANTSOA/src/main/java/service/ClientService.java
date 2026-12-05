package service;

import java.sql.SQLException;
import java.util.ArrayList;

import dao.ClientDao;
import exception.ClientException;
import model.Client;

public class ClientService {
	private final ClientDao  clientdao = new ClientDao();
	public ArrayList<Client> liste() throws SQLException, ClientException{
		return clientdao.tousClients();
	}
}
