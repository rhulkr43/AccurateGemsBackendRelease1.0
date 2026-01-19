package com.pratham.Approval.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratham.Approval.Entity.Emp;

@Repository
public interface EmpRepsitory  extends JpaRepository<Long,Emp>{

}
