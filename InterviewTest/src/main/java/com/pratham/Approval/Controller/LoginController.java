package com.pratham.Approval.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.Approval.Repository.EmployeeRepository;
import com.pratham.Approval.entity.Employee;

@RestController
@RequestMapping("/employee")
public class LoginController {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@PostMapping("/create")
	public String addEMployee(@RequestBody List<Employee> emp) {
		if(emp.size()>0) {
			emp.forEach((e)->{
				int s=employeeRepository.save(e);
			});
			return "data inserted";
		}else {
			
		return "Data Not Found";
	}

	}

}
