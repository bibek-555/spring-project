package com.bway.springproject.service;

import java.util.List;


import com.bway.springproject.model.Employee;

public interface EmployeeService {

	void addemp(Employee emp);

	void deleteEmp(Long id);

	void edit(Employee emp);

	Employee getEmpById(Long id);

	List<Employee> getAllEmps();

	void update(Employee emp);

}
