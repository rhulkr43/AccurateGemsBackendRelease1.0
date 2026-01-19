package com.pratham.Approval.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pratham.Approval.Entity.Emp;

@Service
public interface Empint {
	
	Emp createEmp(Emp emp);
	List<Emp> getAllEmpList();
	Optional<Emp> getById(Long id);
	
	

}
