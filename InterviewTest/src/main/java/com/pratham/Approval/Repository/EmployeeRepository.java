package com.pratham.Approval.Repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.pratham.Approval.entity.Employee;

@Repository
public class EmployeeRepository {

	@Autowired
	private JdbcTemplate jdbctemplete;
	
	public int save(Employee emp) {
		String sql="inset into employee (id,name) values(?,?)";
		return jdbctemplete.update(sql,emp.getId(),emp.getId());
		
	}
	
	
	
}
