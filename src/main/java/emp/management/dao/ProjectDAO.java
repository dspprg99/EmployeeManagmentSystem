package emp.management.dao;
import java.util.Date;
import java.util.List;
import emp.management.dto.Client;
import emp.management.dto.Employee;
import emp.management.dto.Project;

public interface ProjectDAO {
	
	public void addProject(Project project);

	public List<Project> getAllProject();

	public Project getProjectById(String projId);

	public Client getClientByProjectId(String projId);

	public List<Employee> getEmployeeByProjectId(String projId);

	public void deletProject(String proj);

	public void updateProjectExceptId(Project project);

	public void updateEndDateOfProject(String projId, Date newEndDate);

}
