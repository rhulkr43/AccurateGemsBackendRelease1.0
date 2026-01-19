package com.pratham.Approval.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.Approval.Entity.Emp;
import com.pratham.Approval.Repository.EmpRepsitory;

@Service
public class EmpintImpl  implements Empint{

	@Autowired
	private EmpRepsitory empRepsitory;
	@Override
	public Emp createEmp(Emp emp) {
		// TODO Auto-generated method stub
		return empRepsitory.save(emp);
	}

	@Override
	public List<Emp> getAllEmpList() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Emp> getById(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

}
