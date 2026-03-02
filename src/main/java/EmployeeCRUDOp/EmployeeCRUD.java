package EmployeeCRUDOp;

public interface EmployeeCRUD {
	
	void saveEmployee(Employee e);
	void updateEmployeeName(int id,String name);
	void updateEmployeePhone(int id,Long phno);
	void deleteEmployee(int id);
	void findEmployee(int id);
	void finAllEmployees(Employee e);

}
