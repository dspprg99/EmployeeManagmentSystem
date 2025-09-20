package emp.management.dao;

import java.util.List;

import emp.management.dto.Client;
import emp.management.dto.Project;

public interface ClientDAO {
	
	void addClient(Client client);

	public List<Client> getAllClients();

	List<Project> getProjectByClientId(String clientId);

	void updateClientExceptId(Client client);

	void deleteClient(String clientId);

}
