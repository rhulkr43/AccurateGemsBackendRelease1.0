package com.pratham.Repositpry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.Model.Supiler;
import com.pratham.Model.UserVendorMapping;

@Repository
public interface SupilerRepository  extends JpaRepository<Supiler,Long>{

	@Query(nativeQuery=true,value="select * from supiler  where supiler_id=:supilerId GROUP by user_id")
	public List<Supiler> findMappingBysupilerId(long supilerId);
	@Query(nativeQuery=true,value="select * from supiler  where user_id=:userId")
	public List<Supiler> findMappingByUserId(long userId);
	@Query(nativeQuery=true,value="select * from supiler  where user_id=:userId and supiler_id=:supiller")
	public List<Supiler> findMappingByUserIdAndSupiller(long userId,long supiller);
	@Query(nativeQuery=true,value="select * from supiler  where supiler_id=:supilerId")
	public List<Supiler> findMappingBysupilerIdForDisabled(long supilerId);
	@Query(nativeQuery=true,value="select * from supiler  where supiler_id=:supilerId and user_id=:userId and product_name=:pname")
	public List<Supiler> findMappingBysupilerProductValidation(long supilerId,long userId,String pname);
	
	@Query(nativeQuery=true,value="select * from supiler  where supiler_id=:supilerId and user_id=:userId and product_name=:pname")
	public Optional<Supiler> findMappingBysupilerProductValidation1(long supilerId,long userId,String pname);
	
	@Query(nativeQuery=true,value="select * from supiler where supiler_id=:id")
	public List<Supiler> getAllSupilerByUser(long id);

	@Query(nativeQuery=true,value="select * from supiler  where supiler_id=:supilerId and user_id=:userId and product_name=:pname")
	public Optional<Supiler> findValidateSupiller(long supilerId,long userId,String pname);
	
}
