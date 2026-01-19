package com.pratham.product.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pratham.product.Entity.Product;

@Repository
public interface ImageRepository  extends JpaRepository<Product,Long>{
	@Query(value = "SELECT p.id,p.ad,p.adless,p.carat,p.carat_price,p.cat,p.cat1,p.cat2,p.created_by,p.enhancement,p.expance,p.expanceless,p.fluorescence,\r\n"
			+ "p.gold,p.imagename,p.isapproval,p.itemtype,p.kalamani,p.kalamaniless,p.making,p.mini,p.miniless,p.mmsize,p.mukhi,p.netweight,p.netweightless,\r\n"
			+ "p.price,p.product_category_type,p.product_type,p.productname,p.psize,p.psizevalue,p.ptype,p.ptype_value,p.pweight,p.quntity,p.shape,p.totalamount,p.totalexpance,\r\n"
			+ "p.tounch,p.type,p.back_imagename,p.createdon,p.cut,p.descr,p.adminprice,(SELECT s1.supiler_id FROM supiler as s1 WHERE s1.user_id=:userId and p.cat=s1.product_name) as adminorder  from products as p where p.created_by IN( SELECT supiler_id from supiler as s where s.user_id IN(SELECT supiler_id FROM supiler WHERE user_id=:userId) and s.is_active=0) and p.quntity>0 ORDER BY  CAST(p.carat AS DECIMAL(10,2)), RAND();",nativeQuery = true)
		List<Product> getProductByuserIdTeanser(@Param("userId") long userId);
	@Query(value = "SELECT p.id, p.ad, p.adless, p.carat, p.carat_price, p.cat, p.cat1, p.cat2, p.created_by, p.enhancement, p.expance, p.expanceless, p.fluorescence, " +
            "p.gold, p.imagename, p.isapproval, p.itemtype, p.kalamani, p.kalamaniless, p.making, p.mini, p.miniless, p.mmsize, p.mukhi, p.netweight, p.netweightless, " +
            "p.price, p.product_category_type, p.product_type, p.productname, p.psize, p.psizevalue, p.ptype, p.ptype_value, p.pweight, p.quntity, p.shape, p.totalamount, p.totalexpance, " +
            "p.tounch, p.type, p.back_imagename, p.createdon, p.cut, p.descr, p.adminprice, '0' as adminorder  ,qr_code" +
            "FROM products AS p " +
            "WHERE p.created_by IN (SELECT s.supiler_id FROM supiler s WHERE s.user_id = :userId AND s.is_active = 0) " +
            " ORDER BY CAST(p.carat AS DECIMAL(10,2))", 
    nativeQuery = true)
	List<Product> getProductByuserId(@Param("userId") long userId);
	@Query(value = "SELECT  p. * from products as p LEFT JOIN supiler as s On p.created_by=s.supiler_id and p.ptype=s.product_name where s.supiler_id=:userId order by RAND()",nativeQuery = true)
	List<Product> getProductByVendorId(@Param("userId") long userId);
	@Query(value = "SELECT p.id, p.ad, p.adless, p.carat, p.carat_price, p.cat, p.cat1, p.cat2, p.created_by, p.enhancement, " +
	        "p.expance, p.expanceless, p.fluorescence, p.gold, p.imagename, p.isapproval, p.itemtype, p.kalamani, " +
	        "p.kalamaniless, p.making, p.mini, p.miniless, p.mmsize, p.mukhi, p.netweight, p.netweightless, p.price, " +
	        "p.product_category_type, p.product_type, p.productname, p.psize, p.psizevalue, p.ptype, p.ptype_value, " +
	        "p.pweight, p.quntity, p.shape, p.totalamount, p.totalexpance, p.tounch, p.type, p.back_imagename, " +
	        "p.createdon, p.cut, p.descr, p.adminprice,p.qr_code, '0' as adminorder " +
	        "FROM products p " +
	        "LEFT JOIN users u ON p.created_by = u.user_id " +
	        "WHERE u.roles = 'Super Admin' AND p.quntity > 0 " +
	        "ORDER BY CAST(p.carat AS DECIMAL(10,2)), RAND();", nativeQuery = true)
List<Product> getDefaultProductd();

	@Query(value = "("
	        + " SELECT p.* FROM products AS p "
	        + " LEFT JOIN supiler AS s ON p.cat = s.product_name AND p.created_by = s.supiler_id "
	        + " WHERE s.user_id = :userId AND s.is_active = TRUE AND p.quntity > 0 "
	        + ") "
	        + "UNION "
	        + "( "
	        + " SELECT p1.* FROM products AS p1 "
	        + " WHERE p1.created_by = :userId "
	        + ") "
	        + "ORDER BY RAND()", 
	       nativeQuery = true)
	List<Product> getProductByUser(@Param("userId") String userId);

	@Query(value = "("
	        + " SELECT p.* FROM products AS p "
	        + " LEFT JOIN supiler AS s ON p.cat = s.product_name AND p.created_by = s.supiler_id "
	        + " WHERE s.user_id IN(:userId) AND s.is_active = TRUE AND p.quntity > 0 "
	        + ") "
	        + "UNION "
	        + "( "
	        + " SELECT p1.* FROM products AS p1 "
	        
	        + ") "
	        + "ORDER BY RAND()", 
	       nativeQuery = true)
	List<Product> getProductByUserCaching(List<Long> userId);
 @Query(value="SELECT * FROM `products` as p WHERE p.quntity>0 ORDER BY RAND()",nativeQuery = true)
	List<Product> getProductByUserFor();
 
 @Query(value = "SELECT * FROM products p WHERE p.created_by IN (:userId) and p.cat IN(:productNames)  and p.quntity>0  ORDER BY CAST(p.carat AS DECIMAL(10,2))", nativeQuery = true)
 List<Product> getProductByUsernew(
		 @Param("userId") List<Long> userId,
		    @Param("productNames") List<String> productNames
		 );
 @Query(value = "SELECT p.* " +
         "FROM products AS p " +
         "INNER JOIN supiler AS s ON p.created_by = s.supiler_id " +
         "    AND p.cat = s.product_name " +
         "    AND s.is_active = true " +
         "WHERE s.user_id = :userId " +
         "  AND p.quntity > 0 " +
         "ORDER BY CAST(p.carat AS DECIMAL(10,2))", 
 nativeQuery = true)
List<Product> getProductByUserProductdisplay(@Param("userId") Long userId);
 @Query(value = "SELECT * from products as p where p.created_by IN(SELECT supiler_id from supiler WHERE user_id=:userId) and p.cat IN(select s.product_name from supiler as s where s.is_active=true and s.user_id=:userId) and p.quntity>0  ORDER BY CAST(p.carat AS DECIMAL(10,2))", nativeQuery = true)
 Product getProductByUserProductdisplay();
 @Query(value = "SELECT * FROM products p WHERE p.cat=:cat and quntity>0  ORDER BY CAST(p.carat AS DECIMAL(10,2))", nativeQuery = true)
 List<Product> getProductByCatName(@Param("cat") String cat);
 
 @Query(value = "SELECT p.* " +
         "FROM products AS p " +
         "INNER JOIN supiler AS s ON p.created_by = s.supiler_id " +
         "    AND p.cat = s.product_name " +
         "    AND s.is_active = true " +
         "WHERE s.user_id IN(:id)  AND   p.cat=:cat" +
         "  AND p.quntity > 0 " +
         "ORDER BY CAST(p.carat AS DECIMAL(10,2))", 
 nativeQuery = true)
 List<Product> getProductByCatNameAfterLogin(@Param("cat") String cat,@Param("id") Long id);
 @Query(value="SELECT p.* FROM products p " +
	       "INNER JOIN supiler s ON p.created_by = s.supiler_id " +
	       "AND p.cat = s.product_name " +
	       "AND s.is_active = true " +
	       "WHERE p.created_by IN(:userIds) " +
	       "AND p.quntity > 0 " +
	       "GROUP BY p.id " +
	       "ORDER BY CAST(p.carat AS DECIMAL(10,2))", nativeQuery = true)
	List<Product> getProductByUserProductdisplayIn(@Param("userIds") List<Long> userIds);
 
 @Query(value = "SELECT p.* " +
	        "FROM products AS p " +
	        "INNER JOIN supiler AS s ON p.created_by = s.supiler_id " +
	        "    AND p.cat = s.product_name " +
	        "    AND s.is_active = true " +
	        "WHERE p.created_by IN(:id) " +
	        "  AND p.cat = :cat " +
	        "  AND p.quntity > 0 " +
	        "GROUP BY p.id " +
	        "ORDER BY CAST(p.carat AS DECIMAL(10,2))",
	       nativeQuery = true)
	List<Product> getProductByCatNameAfterLoginIN(@Param("cat") String cat, @Param("id") List<Long> userIds);

 @Query(value="SELECT * FROM products p WHERE p.created_by=:createdBy ",nativeQuery=true)
 List<Product> getProductByCreatedBy(@Param("createdBy") String createdBy);
 @Query(value = "SELECT * FROM products p " +
	       "WHERE p.created_by IN (:userIds) " +
	       "AND p.cat IN (:productNames) " +
	       "AND p.quantity > 0 " +
	       "ORDER BY CAST(p.carat AS DECIMAL(10,2))", nativeQuery = true)
	List<Product> getProductByUserProductdisplayUpdate(
	       @Param("userIds") List<Long> userIds,
	       @Param("productNames") List<String> productNames);
 
 
	
	

	
}
