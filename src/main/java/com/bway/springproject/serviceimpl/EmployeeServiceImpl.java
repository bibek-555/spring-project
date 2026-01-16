package com.bway.springproject.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bway.springproject.model.Employee;
import com.bway.springproject.repository.EmployeeRepository;
import com.bway.springproject.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	@Autowired
	private EmployeeRepository empRepo;
	
	@Override
	public void addemp(Employee emp) {
		// TODO Auto-generated method stub
		empRepo.save(emp);
		
		
	}

	@Override
	public void deleteEmp(Long id) {
		// TODO Auto-generated method stub
		empRepo.deleteById(id);
		
	}

	@Override
	public void edit(Employee emp) {
		// TODO Auto-generated method stub
		empRepo.save(emp);
		
	}

	@Override
	public Employee getEmpById(Long id) {
		// TODO Auto-generated method stub
		return empRepo.findById(id).get();
	}

	@Override
	public List<Employee> getAllEmps() {
		/*
		 * List<Employee> emps = empRepo.findAll();
		 * 
		 * // Force loading of departments for JSON emps.forEach(emp ->
		 * emp.getDepartments().size());
		 * 
		 * return emps;
		 */
		return empRepo.findAll();
	}

	@Override
	 public void update(Employee emp) {
		empRepo.save(emp);
    }

}
