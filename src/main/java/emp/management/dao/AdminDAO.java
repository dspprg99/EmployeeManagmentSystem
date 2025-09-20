package emp.management.dao;


import java.util.List;

import emp.management.dto.Project;

public interface AdminDAO {

	public List<Project> projDetailsOnEmployeeId(String empId);

	public void assignProjectToEmployee(String empId, String projId);

	public void releaseEmployeeFromProject(String empId);

	// Project related Method
	// Client related Method

}
