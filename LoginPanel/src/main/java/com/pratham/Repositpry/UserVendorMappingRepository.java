package com.pratham.Repositpry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.Model.UserVendorMapping;

@Repository
public interface UserVendorMappingRepository  extends JpaRepository<UserVendorMapping,Long>{

   @Query(nativeQuery=true,value="select * from user_vendor_mapping where vendor_id=:vendorId")
	public List<UserVendorMapping> findMappingByVendorId(long vendorId);
	@Query(nativeQuery=true,value="select * from user_vendor_mapping where user_id=:userId")
	public List<UserVendorMapping> findMappingByuserId(long userId);

}
