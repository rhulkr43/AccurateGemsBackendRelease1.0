package com.pratham.Repositpry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.Model.Supiler;
import com.pratham.Model.UploadType;

@Repository
public interface UploadTypeRepository extends JpaRepository<UploadType,Long> {

	
	
	@Query(nativeQuery=true,value="select * from upload_type  where id IN(:lonst)")
	public List<UploadType> getByList(List<Long> lonst);
	
	
}
