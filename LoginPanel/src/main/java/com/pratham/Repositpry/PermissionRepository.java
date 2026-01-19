package com.pratham.Repositpry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratham.Model.Permission;

@Repository
public interface PermissionRepository extends JpaRepository<Permission,Long> {

	Permission findByUserId(Long id);

}
