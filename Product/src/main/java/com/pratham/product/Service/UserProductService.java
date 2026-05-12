package com.pratham.product.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.pratham.product.InMemoryCaching;
import com.pratham.product.UtiilsConstraints;
import com.pratham.product.DTO.ApiAccessDTO;
import com.pratham.product.DTO.ProductDTO;
import com.pratham.product.DTO.ShapeDTO;
import com.pratham.product.DTO.SupilerDTO;
import com.pratham.product.DTO.SupplierWithProducts;
import com.pratham.product.DTO.UserDTO;
import com.pratham.product.Entity.ApiAccess;
import com.pratham.product.Entity.Product;
import com.pratham.product.Entity.Supiler;
import com.pratham.product.Entity.User;
import com.pratham.product.Repository.ApiAccessRepository;
import com.pratham.product.Repository.ImageRepository;
import com.pratham.product.Repository.SupilerRepository;
import com.pratham.product.Repository.UserRepository;
import com.pratham.productUtills.ApiResponse;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class UserProductService {
	
	@Autowired
	private ImageRepository imageRepository;
	
	
	@Autowired
	private SupilerRepository supilerRepository;
	@Autowired
	private ApiAccessRepository apiAccessRepository;
	
	@Autowired
	UtiilsConstraints utiilsConstraints;
	@Autowired
	 private  InMemoryCaching product;
	
	@Autowired
	private UserRepository userRepository;
	
	@Value("${token.api}")
    private String token;
	
	  private final Cache<Long, Product> defaultproductCache = Caffeine.newBuilder()
	            .expireAfterWrite(10, TimeUnit.MINUTES)
	            .maximumSize(10000)
	            .build();
	
	@Async
	@CachePut(value = "getProductByAdmin", key = "#apiAccess.userId")
	public CompletableFuture<ApiResponse> getProductByAdmin(ApiAccessDTO apiAccess) {

	    ApiResponse apiResponse = new ApiResponse();
	    Map<String, Object> data = new HashMap<>();

	    // 1️⃣ Validate API access
	    Optional<ApiAccess> apiAccessValidate = apiAccessRepository.getByUserId(apiAccess.getUserId());
	    if (!apiAccessValidate.isPresent()) {
	        apiResponse.setStatus(false);
	        apiResponse.setMessage("You Have No Access");
	        apiResponse.setData(data);
	        return CompletableFuture.completedFuture(apiResponse);
	    }

	    ApiAccess access = apiAccessValidate.get();
	    if (!apiAccess.getToken().equals(access.getToken())) {
	        apiResponse.setStatus(false);
	        apiResponse.setMessage("Invalid Token");
	        return CompletableFuture.completedFuture(apiResponse);
	    }

	    // 2️⃣ Get Supilers for the user
	    List<Long> userIds = Collections.singletonList(apiAccess.getUserId());
	    List<Supiler> supilers = supilerRepository.findMappingBySupilerTest(userIds);

	    List<Supiler> activeSupilers = supilers.stream()
	            .filter(Supiler::isActive)
	            .collect(Collectors.toList());

	    // 3️⃣ Map Supiler -> Product Names
	    Map<Long, List<String>> supilerProducts = activeSupilers.stream()
	            .collect(Collectors.groupingBy(
	                    Supiler::getSupiler_id,
	                    Collectors.mapping(Supiler::getProduct_name, Collectors.toList())
	            ));

	    List<Long> activeSupilerIds = new ArrayList<>(supilerProducts.keySet());
	    List<String> allProductNames = supilerProducts.values().stream()
	            .flatMap(List::stream)
	            .distinct()
	            .collect(Collectors.toList());

	    // 4️⃣ Fetch primary products
	    List<Product> productListPrimary = imageRepository.getProductByUsernew(activeSupilerIds, allProductNames);
	    productListPrimary.forEach(p -> {
	        p.setCreatedBy(p.getCreatedBy());
	        p.setAdminorder(p.getCreatedBy());
	    });

	    // 5️⃣ Fetch Supiler admin details
	    List<Supiler> supilerAdmin = supilerRepository.findBySupilerIdAndProductNames(activeSupilerIds, allProductNames);
	    Map<Long, List<String>> supilerProductsAdmin = supilerAdmin.stream()
	            .filter(Supiler::isActive)
	            .collect(Collectors.groupingBy(
	                    Supiler::getSupiler_id,
	                    Collectors.mapping(Supiler::getProduct_name, Collectors.toList())
	            ));

	    List<Long> activeSupilerIdsFilter = new ArrayList<>(supilerProductsAdmin.keySet());
	    List<String> allProductNamesFinal = supilerProductsAdmin.values().stream()
	            .flatMap(List::stream)
	            .distinct()
	            .collect(Collectors.toList());

	    // 6️⃣ Fetch final products
	    List<Product> productList = imageRepository.getProductByUsernew(activeSupilerIdsFilter, allProductNamesFinal);
	    productList.forEach(p -> {
	        p.setCreatedBy(p.getCreatedBy());
	        supilerAdmin.stream()
	                .filter(x -> x.getSupiler_id() == Long.parseLong(p.getCreatedBy()))
	                .findFirst()
	                .ifPresent(ad -> p.setAdminorder("" + ad.getUser_id()));
	    });

	    // 7️⃣ Combine & shuffle products
	    List<Product> combinedProducts = Stream.concat(productListPrimary.stream(), productList.stream())
	            .distinct()
	            .collect(Collectors.toList());

	    Collections.shuffle(combinedProducts);

	    combinedProducts.forEach(p -> {
	        p.setImagename("http://192.250.228.123/~accurategem/public_html/server_9005/" + p.getImagename());
	        p.setBackImagename("http://192.250.228.123/~accurategem/public_html/server_9005/" + p.getBackImagename());
	    });

	    // 8️⃣ Prepare response
	    if (!combinedProducts.isEmpty()) {
	        data.put("list", combinedProducts);
	        apiResponse.setStatus(true);
	        apiResponse.setData(data);
	        apiResponse.setMessage("Supiler Found: " + combinedProducts.size());
	    } else {
	        apiResponse.setStatus(false);
	        apiResponse.setMessage("Supiler Not Found");
	    }

	    return CompletableFuture.completedFuture(apiResponse);
	}

	@Async
	public CompletableFuture<ApiResponse> getDataByUserIdnewBefor(Long userId) {
	    ApiResponse apiResponse = new ApiResponse();
	    Map<String, Object> data = new HashMap<>();
	    
	    try {
	        // Fetch user synchronously
	        UserDTO userValidate = utiilsConstraints.getUserDTOById(userId);
	        
	        if (userValidate == null) {
	            apiResponse.setStatus(false);
	            apiResponse.setMessage("User not found");
	            return CompletableFuture.completedFuture(apiResponse);   
	        }

	        if (!"Active".equalsIgnoreCase(userValidate.getStatus())) {
	            apiResponse.setStatus(false);
	            apiResponse.setMessage("Your Id has been inactive, please connect with " + userValidate.getShopName());
	            return CompletableFuture.completedFuture(apiResponse);
	        }

	        Long vendorId = Long.parseLong(userValidate.getVendorid());
	        System.out.println("vendorId: " + userValidate.getSupiler().toString());
	        
	        // Load shapes synchronously
	        List<ShapeDTO> shapeList = utiilsConstraints.getShapeAll();
	        
	        // Load products from DB synchronously
	        List<Product> productListPrimary = imageRepository.getProductByUserProductdisplay(vendorId);

	        // Convert shape list to map for faster lookup
	        Map<String, ShapeDTO> shapeMap = shapeList.stream()
	                .collect(Collectors.toMap(s -> s.getId().toString(), s -> s));

	        // Process products
	        for (Product product : productListPrimary) {
	            product.setAdminorder(userValidate.getVendorid());

	            // Attach shape if found
	            ShapeDTO shapeDTO = shapeMap.get(product.getShape());
	            if (shapeDTO != null) {
	                product.setShapeObj(shapeDTO);
	            }
	            
	            System.out.println(product.getAdminorder());
	            
	            // Attach product user
	            UserDTO productUser = utiilsConstraints.getUserDTOById(Long.parseLong(product.getAdminorder()));
	            product.setProductUser(productUser);
	        }

	        apiResponse.setStatus(true);
	        apiResponse.setMessage("List Of Product");
	        data.put("total", productListPrimary.size());
	        data.put("list", productListPrimary);
	        apiResponse.setData(data);

	    } catch (Exception e) {
	        apiResponse.setStatus(false);
	        apiResponse.setMessage("Error: " + e.getMessage());
	    }
	    
	    return CompletableFuture.completedFuture(apiResponse);
	}
	@Cacheable("getDataByUserIdnew")
	public ApiResponse getDataByUserIdnew(Long userId) {
	    ApiResponse apiResponse = new ApiResponse();
	    Map<String, Object> data = new HashMap<>();
	    
	    try {
	        // Fetch user synchronously
	    	Optional<User> user=userRepository.findById(userId);
	    	System.out.println(user.isPresent());
	        if (!user.isPresent()) {
	            apiResponse.setStatus(false);
	            apiResponse.setMessage("User not found");
	            return apiResponse;   
	        }
User u=user.get();
	        if (!"Active".equalsIgnoreCase(u.getStatus())) {
	            apiResponse.setStatus(false);
	            apiResponse.setMessage("Your Id has been inactive, please connect with " + u.getShopName());
	            return apiResponse;
	        }
	        List<Long> userIds=new ArrayList<Long>();
	        userIds.add(userId);
	        if(u.getVendorid()!=null || u.getVendorid()!="null" ) {
	        
	        	userIds.add(Long.parseLong(u.getVendorid()));
	        	  List<Supiler> supiler=supilerRepository.findMappingBySupiler(userIds);
	        	  supiler.forEach((c)->{
	        		  userIds.add(c.getSupiler_id());
	        	  });
	        }
	  System.out.println(u.getVendorid()+"=="+userIds.toString()+"=="+userId);
	  List<Product> filteredProducts=imageRepository.getProductByUserProductdisplayIn(userIds);
	 
	  filteredProducts.forEach((v)->{
	        	Optional<Supiler> sup=supilerRepository.findByValidateIsAdminForOrder(Long.parseLong(v.getCreatedBy()), v.getCat(), userId);
	        	System.out.println("sup"+sup.isPresent()+"v.getCreatedBy()"+v.getCreatedBy()+"v.getCat()"+v.getCat()+"userId"+userId);
	        	if(sup.isPresent()) {
	        		Supiler supi=sup.get();
	        		System.out.println("supi"+supi.getSupiler_id()+"="+supi.getUser_id());
	        		v.setAdminorder(String.valueOf(supi.getSupiler_id()));
	        		}else {
	        			v.setAdminorder(String.valueOf(u.getVendorid()));
	    	    	}
	        	UserDTO productUser=product.getUser(Long.parseLong(v.getAdminorder()));
        		v.setProductUser(productUser);
        		
//	        	Optional<Supiler> sup1=supilerRepository.findByValidateIsAdminForOrder(Long.parseLong(v.getCreatedBy()), v.getCat(), Long.parseLong(userValidate.getVendorid()));
//	        	System.out.println("sup1sup1sup1"+sup1.isPresent());
//	        	if(sup1.isPresent()) {
//	        		Supiler supi1=sup.get();
//	        		v.setAdminorder(String.valueOf(supi1.getSupiler_id()));
//	        		UserDTO productUser=product.getUser(Long.parseLong(v.getAdminorder()));
//	           	 v.setProductUser(productUser);
//	        	}
	       	 
    
	        	//Optional<Supiler> supv=supilerRepository.findByValidateIsAdminForOrder(Long.parseLong(userValidate.getVendorid()), v.getCat(), userId);
		        
	        	
	  	       });
	      
	        apiResponse.setStatus(true);
	        apiResponse.setMessage("List Of Product");
	        data.put("total", filteredProducts.size());
	        data.put("list", filteredProducts);
	        apiResponse.setData(data);

	    } catch (Exception e) {
	        apiResponse.setStatus(false);
	        apiResponse.setMessage("Error: " + e.getMessage());
	    }
	    
	    return apiResponse;
	}
	@Async
	@CachePut(value = "UserIdnewOld", key = "#userId")
	public CompletableFuture<ApiResponse> getDataByUserIdnewold(Long userId) {
	    ApiResponse apiResponse = new ApiResponse();
	    Map<String, Object> data = new HashMap<>();
	    
	    try {
	        // Fetch user synchronously
	        UserDTO userValidate = utiilsConstraints.getUserDTOById(userId);
	        
	        if (userValidate == null) {
	            apiResponse.setStatus(false);
	            apiResponse.setMessage("User not found");
	            return CompletableFuture.completedFuture(apiResponse);   
	        }

	        if (!"Active".equalsIgnoreCase(userValidate.getStatus())) {
	            apiResponse.setStatus(false);
	            apiResponse.setMessage("Your Id has been inactive, please connect with " + userValidate.getShopName());
	            return CompletableFuture.completedFuture(apiResponse);
	        }

	        Long vendorId = Long.parseLong(userValidate.getVendorid());
	        System.out.println("vendorId: " + vendorId);
	        
	        // Load shapes synchronously
	        List<ShapeDTO> shapeList = utiilsConstraints.getShapeAll();
	        
	        // Load products from DB synchronously
	        List<Product> productListPrimary = imageRepository.getProductByUserProductdisplay(vendorId);

	        // Convert shape list to map for faster lookup
	        Map<String, ShapeDTO> shapeMap = shapeList.stream()
	                .collect(Collectors.toMap(s -> s.getId().toString(), s -> s));

	        // Process products
	        for (Product product : productListPrimary) {
	            product.setAdminorder(userValidate.getVendorid());

	            // Attach shape if found
	            ShapeDTO shapeDTO = shapeMap.get(product.getShape());
	            if (shapeDTO != null) {
	                product.setShapeObj(shapeDTO);
	            }
	            
	            System.out.println(product.getAdminorder());
	            
	            // Attach product user
	            UserDTO productUser = utiilsConstraints.getUserDTOById(Long.parseLong(product.getAdminorder()));
	            product.setProductUser(productUser);
	        }

	        apiResponse.setStatus(true);
	        apiResponse.setMessage("List Of Product");
	        data.put("total", productListPrimary.size());
	        data.put("list", productListPrimary);
	        apiResponse.setData(data);

	    } catch (Exception e) {
	        apiResponse.setStatus(false);
	        apiResponse.setMessage("Error: " + e.getMessage());
	    }
	    
	    return CompletableFuture.completedFuture(apiResponse);
	}
	public ApiResponse getDataByUserIdnewV1(Long userId) {
	    ApiResponse apiResponse = new ApiResponse();
	    Map<String, Object> data = new HashMap<>();
	  UserDTO user=  product.getUser(userId);
	  if(user!=null) {
		  	if(user.getStatus().equals("Active")) {
		  		
		  		
		  		data.put("user", user.getVendorid());
		  		apiResponse.setData(data);
		  	}else {
		  		apiResponse.setMessage("User Has Been InActive");
				  apiResponse.setStatus(false);
		  	}
	  }else {
		  apiResponse.setMessage("User Not Found");
		  apiResponse.setStatus(false);
	  }
	  return apiResponse;
	}


	public List<Product> getDataListSupillerProduct(long userId) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<Long> UserId=Arrays.asList(userId);
		List<Supiler> supiler=supilerRepository.findMappingBySupiler(UserId);
		List<Supiler> activeProducts = supiler.stream()
		            .filter(Supiler::isActive)
		            .collect(Collectors.toList());
		   Map<Long, List<String>> distinctSupilerProducts = supiler.stream()
				    .filter(Supiler::isActive) // filter active only
				    .collect(Collectors.groupingBy(
				        Supiler::getSupiler_id,                   // group by supilerId
				        Collectors.mapping(Supiler::getProduct_name, Collectors.toList()) // collect product names
				    ));
		   List<Long> activeSupilerIds = new ArrayList<>(distinctSupilerProducts.keySet());
		   List<String> allProductNames = distinctSupilerProducts.values()
				    .stream()
				    .flatMap(List::stream)
				    .distinct()
				    .collect(Collectors.toList());
			List<Product> productListPrimary=imageRepository.getProductByUsernew(activeSupilerIds,allProductNames);
			if(productListPrimary.size()>0) {
				productListPrimary.forEach(p->{
					if(p.getCreatedBy().equals(userId)) {
						p.setAdminorder(""+p.getCreatedBy());
						
				 }else {
						p.setAdminorder(""+userId);
						
				 }
				});
			}
		  List<Supiler> supilerAdmin=supilerRepository.findBySupilerIdAndProductNames(activeSupilerIds,allProductNames);
		   
		   Map<Long, List<String>> distinctSupilerProducts1 = supilerAdmin.stream()
				    .filter(Supiler::isActive) // filter active only
				    .collect(Collectors.groupingBy(
				        Supiler::getSupiler_id,                   // group by supilerId
				        Collectors.mapping(Supiler::getProduct_name, Collectors.toList()) // collect product names
				    ));
		   List<Long> activeSupilerIdsFilter = new ArrayList<>(distinctSupilerProducts1.keySet());
		   List<String> allProductNamesFinal = distinctSupilerProducts1.values()
				    .stream()
				    .flatMap(List::stream)
				    .distinct()
				    .collect(Collectors.toList());
			 List<Product> productList=imageRepository.getProductByUsernew(activeSupilerIdsFilter,allProductNamesFinal);
			 if(productList.size()>0) {
				 productList.forEach(p->{
					 if(p.getCreatedBy().equals(userId)) {
							p.setAdminorder(""+p.getCreatedBy());
							
					 }else {
							p.setAdminorder(""+userId);
							
					 }
							});
				}
			 List<Product> combinedProducts = Stream.concat(productListPrimary.stream(), productList.stream())
					    .distinct() // relies on Product.equals() and hashCode()
					    .collect(Collectors.toList());
	//		
			 Collections.shuffle(combinedProducts);

		        // Return a sublist of 'limit' size, or the entire list if it's smaller
			 List<Product> combinedProducts1= combinedProducts.stream()
		                               .limit(Math.min(combinedProducts.size(), combinedProducts.size()))
		                               .collect(Collectors.toList());
			 combinedProducts1.forEach((s)->{
				    Long shapeId = (s.getShape() != null && !"null".equalsIgnoreCase(s.getShape().trim()))
				            ? Long.parseLong(s.getShape())
				            : null;

				    Mono<UserDTO> userMono = utiilsConstraints.getUserByIdAsync(userId);
				    Mono<ShapeDTO> shapeMono = (shapeId != null)
				            ? utiilsConstraints.getShapeByIdAsync(shapeId)
				            : Mono.empty();

				    // Run both calls in parallel
				    Mono.zip(userMono, shapeMono.defaultIfEmpty(null))
				        .subscribe(tuple -> {
				            UserDTO user = tuple.getT1();
				            ShapeDTO shape = tuple.getT2();

				            // Set user
				            s.setProductUser(user);

				            // Set shape if exists
				            if (shape != null) {
				                s.setShapeObj(shape);
				            } else {
				                s.setShapeObj(null);
				            }
				        });
			 });
		return combinedProducts;
		
	}
	    public ApiResponse getDataByUserIdAsync(long userId) {
	        ApiResponse apiResponse = new ApiResponse();

	        // Fetch products for user
	       List<Product> list = imageRepository.getProductByUser(String.valueOf(userId));
	       // List<Product> list=product.getUserProductById(userId);
	        if (!list.isEmpty()) {
	            apiResponse.setStatus(true);
	            Map<String, Object> data = new HashMap<>();
	            data.put("list", list);
	            apiResponse.setData(data);
	            apiResponse.setMessage("List Of User Product: " + list.size());
	        } else {
	            apiResponse.setStatus(false);
	            apiResponse.setMessage("No Product Found");
	        }

	        return apiResponse;
	    }
	public ApiResponse getDataByUserIdV1(long userId) {
		ApiResponse apiResponse=new ApiResponse();
		Supiler admin;
		List<Product> list=imageRepository.getProductByuserId(userId);
		List<Product> listnew=imageRepository.getProductByuserIdTeanser(userId);
		List<ProductDTO> transfer=new ArrayList<>();
		if(listnew.size()>0) {
			
				list.addAll(listnew);
		
		}
		if(list.size()>0) {
			apiResponse.setStatus(true);
			Map<String,Object> data=new HashMap<String,Object>();
			
			data.put("list", list);
			apiResponse.setData(data);
			apiResponse.setMessage("List Of User Product"+list.size());
			
		}else {
			apiResponse.setStatus(false);
			
			apiResponse.setMessage("No Product Found");
		}
		return apiResponse;
		
	}

	public ApiResponse getDataByVendorId(long VendorId) {
		ApiResponse apiResponse=new ApiResponse();
		
		List<Product> list=imageRepository.getProductByVendorId(VendorId);
		if(list.size()>0) {
			apiResponse.setStatus(true);
			Map<String,Object> data=new HashMap<String,Object>();
			data.put("list", list);
			apiResponse.setData(data);
			apiResponse.setMessage("List Of User Product");
			
		}else {
			
			apiResponse.setStatus(false);
				apiResponse.setMessage("List Of User Product");
		}
		return apiResponse;
		
	}
	
	@Async
	@CachePut(value = "productByCategoryCache", key = "#cat + '_' + #userId")
    public CompletableFuture<ApiResponse> getProductByCatNameAsync(String cat, Long userId) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> data = new HashMap<>();
        List<Product> products = null;
        // Fetch user asynchronously (blocking fetch converted to future for consistency)
     //   UserDTO user = product.getUser(userId);
       Optional<User> user1=userRepository.findById(userId);
        // keep sync or convert to Mono/CF if available
        if (user1.isPresent()) {
            User user=user1.get();
        	
            if ("Super Admin".equals(user.getRole())) {
                products = imageRepository.getProductByCatName(cat);
            } else {
            	List<Long> userIds=new ArrayList<>();
            	userIds.add(userId);
            	
            	userIds.add(Long.parseLong(user.getVendorid()));
            	  List<Supiler> supiler=supilerRepository.findMappingBySupiler(userIds);
	        	  supiler.forEach((c)->{
	        		  userIds.add(c.getSupiler_id());
	        	  });
                products = imageRepository.getProductByCatNameAfterLoginIN(cat, userIds);
           
            }
            
            products.forEach((v)->{
            	Optional<Supiler> sup = supilerRepository.findByValidateIsAdminForOrder(
            	        Long.parseLong(v.getCreatedBy()), 
            	        v.getCat(), 
            	        user.getId()
            	);

            	System.out.println("sup present? " + sup.isPresent());

            	if (sup.isPresent()) {
            	    Supiler supi = sup.get();
            	    v.setAdminorder(String.valueOf(supi.getSupiler_id()));
            	} else {
            	    // Optional is empty, use the user's vendor ID
            	    v.setAdminorder(String.valueOf(user.getVendorid()));
            	}
            	Optional.ofNullable(product.getUser(Long.parseLong(v.getAdminorder())))
                .ifPresent(v::setProductUser);
            	if (v.getShape() != null && !v.getShape().equalsIgnoreCase("null") && !v.getShape().isEmpty()) {
            	    Optional.ofNullable(product.getShape(Long.parseLong(v.getShape())))
            	            .ifPresent(v::setShapeObj);
            	}

            	
            	
            	System.out.println("asdsd"+v.getAdminorder());
      	       
            	
            });

            // Prepare response
            if (!products.isEmpty()) {
                data.put("list", products);
                apiResponse.setMessage(String.valueOf(products.size()));
                apiResponse.setData(data);
                apiResponse.setStatus(true);
            } else {
                apiResponse.setData(data);
                apiResponse.setMessage("0");
                apiResponse.setStatus(false);
            }
          }
    

        return CompletableFuture.completedFuture(apiResponse);
    }

	@Cacheable("getDefaultProduct")
	public ApiResponse getDefaultProduct() {
	    ApiResponse apiResponse = new ApiResponse();
	    Map<String,Object> object=new HashMap<String,Object>();
	   
	   List<Product> productListAdmin=getProductByUser("1");
	    if(productListAdmin.size()>0) {
	    	object.put("list", productListAdmin);
	    	apiResponse.setData(object);
	    	apiResponse.setStatus(true);
	    	apiResponse.setMessage("Product Found"+productListAdmin.size());
	    }else {
	    	apiResponse.setStatus(false);
	    	apiResponse.setMessage("Product Found");
	    }
	    return apiResponse;
	}
	public ApiResponse getDefaultproductV1() {
	    ApiResponse apiResponse = new ApiResponse();
	    List<Product> list = imageRepository.getDefaultProductd();
	    Collections.shuffle(list);

        // Return a sublist of 'limit' size, or the entire list if it's smaller
	    List<Product> list1= list.stream()
                               .limit(Math.min( list.size(), list.size()))
                               .collect(Collectors.toList());
	    if (!list1.isEmpty()) {
	        apiResponse.setStatus(true);

	        // Using Stream API to group products by category
	        Map<String, List<Product>> groupedProducts = list1.stream()
	                .collect(Collectors.groupingBy(Product::getProductCategoryType)); // Replace with actual method

	        Map<String, Object> data = new HashMap<>();
	        data.put("categoryWise", groupedProducts);
	        apiResponse.setData(data);
	        apiResponse.setMessage("Grouped List of User Products by Category");
	    } else {
	        apiResponse.setStatus(false);
	        apiResponse.setMessage("No User Products Found");
	    }

	    return apiResponse;
	}

	@Cacheable(value = "userProductCache", key = "#userId", unless = "#result == null || #result.isEmpty()")
	public List<Product> getProductByUser(String userId) {
	    
	    // 1️⃣ Fetch initial product list
	    List<Product> productList = imageRepository.getProductByUser(userId);
	    
	    // 2️⃣ Synchronous enrichment for each product
	    for (Product p : productList) {
	        // Set admin order
	        if (!p.getCreatedBy().equals(userId)) {
	            p.setAdminorder(userId);
	        } else {
	            p.setAdminorder(p.getCreatedBy());
	        }

	        // Synchronous user enrichment
	        try {
	            UserDTO userDto = utiilsConstraints.getUserDTOById(Long.parseLong(p.getCreatedBy()));
	            p.setProductUser(userDto);
	        } catch (Exception e) {
	          //  log.warn("Failed to fetch user for product: {}", p.getCreatedBy(), e);
	        }

	        // Synchronous shape enrichment
	        if (p.getShape() != null && !"null".equalsIgnoreCase(p.getShape().trim()) && !p.getShape().trim().isEmpty()) {
	            try {
	                ShapeDTO shapeDto = utiilsConstraints.getShapeDTOById(Long.parseLong(p.getShape()));
	                p.setShapeObj(shapeDto);
	            } catch (Exception e) {
	                //log.warn("Failed to fetch shape: {}", p.getShape(), e);
	            }
	        }
	    }
	    
	    return productList;
	}
public List<Long> mapTId(String createdBy){
	return imageRepository.findAll()
				.stream()
				.map(Product::getId)
				.toList();

	
}
	
public Long generateMissingId(List<Long> ids, String createdBy) {

    Long expected = 1L;

    for (Long id : ids) {
        if (!id.equals(expected)) {
            break;
        }
        expected++;
    }
    
    return expected;
}
}
