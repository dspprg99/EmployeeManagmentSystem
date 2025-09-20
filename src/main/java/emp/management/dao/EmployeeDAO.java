package emp.management.dao;

import java.util.Date;
import java.util.List;

import emp.management.dto.Employee;

public interface EmployeeDAO {

	public void addEmployee(Employee employee);

	public List<Employee> getEmpDetailOnDOJoining(Date empJoiningDate);

	public Employee getEmpDetailOnEmployeeId(String empId);

	public Employee getEmpDetailOnEmployeeEmail(String empEmail);

	public List<Employee> getEmpDetailsOnDateRange(Date startDate, Date endDate);

	public void deleteEmployee(String empId);

	public void updateExceptIdandEmail(Employee employee);

	public List<Employee> getBenchEmployee();// Not assign to any project
}
