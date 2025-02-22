package com.pratham.Approval.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.Approval.Controller.ApiResponse;
import com.pratham.Approval.Entity.Product;
import com.pratham.Approval.Entity.ProductOnApproval;
import com.pratham.Approval.Entity.UpdateBulk;
import com.pratham.Approval.Repository.ProductOnApprovalRepository;
import com.pratham.Approval.Repository.ProductReturnRepository;
import com.pratham.Approval.Repository.productRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
public class ProductOnApprovalService {

    @Autowired
    private ProductOnApprovalRepository repository;
    
    @Autowired
    private productRepository prodRepository;
    
    @Autowired
    private ProductReturnRepository productReturnRepository;

    public ApiResponse getAllApprovals() {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
    	List<ProductOnApproval> list=repository.findAll();
    	if(list.size()>0) {
    	list.forEach((p)->{
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	});
    	data.put("approval", list);
    apiResponse.setMessage("Approval Found");
    apiResponse.setStatus(true);
    apiResponse.setData(data);
    	}else {
    		 apiResponse.setMessage("Approval Not Found");
    		    apiResponse.setStatus(false);
    		   
    	}
    	
        return apiResponse;
    }
    public ApiResponse getAllApprovalsByUserIdDetails(Long userId,Long productUserId) {
    	List<ProductOnApproval> approval=repository.getProductByUserList(userId,productUserId);
      	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
    	
    	if(approval.size()>0) {
    		approval.forEach((p)->{
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	});
    data.put("approval", approval);
    apiResponse.setMessage("Approval Found");
    apiResponse.setStatus(true);
    apiResponse.setData(data);
    	}else {
    		 apiResponse.setMessage("Approval Not Found");
    		    apiResponse.setStatus(false);
    		   
    	}
    	
        return apiResponse;
       
    }
    
    public ApiResponse getProductByUserApprovalMemoId() {
    	List<ProductOnApproval> approval=repository.getProductByUserApprovalMemoId();
      	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
    	
    	if(approval.size()>0) {
    		approval.forEach((p)->{
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	});
    data.put("approval", approval);
    apiResponse.setMessage("Approval Found");
    apiResponse.setStatus(true);
    apiResponse.setData(data);
    	}else {
    		 apiResponse.setMessage("Approval Not Found");
    		    apiResponse.setStatus(false);
    		   
    	}
    	
        return apiResponse;
       
    }
    public ApiResponse getProductByApprovalMemoId(Long approval_memo_id) {
    	List<ProductOnApproval> approval=repository.getProductByApprovalMemoId(approval_memo_id);
      	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
    	
    	if(approval.size()>0) {
    		approval.forEach((p)->{
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	});
    data.put("approval", approval);
    apiResponse.setMessage("Approval Found");
    apiResponse.setStatus(true);
    apiResponse.setData(data);
    	}else {
    		 apiResponse.setMessage("Approval Not Found");
    		    apiResponse.setStatus(false);
    		   
    	}
    	
        return apiResponse;
       
    }

    public ApiResponse getAllApprovalsByUserId(Long userId,String status) {
    	List<ProductOnApproval> approval=repository.getProductByuserId(userId,status);
      	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
    	
    	if(approval.size()>0) {
    		approval.forEach((p)->{
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	});
    data.put("approval", approval);
    apiResponse.setMessage("Approval Found");
    apiResponse.setStatus(true);
    apiResponse.setData(data);
    	}else {
    		 apiResponse.setMessage("Approval Not Found");
    		    apiResponse.setStatus(false);
    		   
    	}
    	
        return apiResponse;
       
    }
    public ApiResponse getAllApprovalsByOwnerId(Long userId,String status) {
        List<ProductOnApproval> approval=  repository.getProductByProductOwner(userId,status);
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
    	if(approval.size()>0) {
    		approval.forEach((p)->{
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	});
    		data.put("approval", approval);
    apiResponse.setMessage("Approval Found");
    apiResponse.setStatus(true);
    apiResponse.setData(data);
    	}else {
    		 apiResponse.setMessage("Approval Not Found");
    		    apiResponse.setStatus(false);
    		   
    	}
    	
        return apiResponse;
       
    }
    public ApiResponse getAllApprovalsByOwnerIdDetails(Long userId,String status) {
        List<ProductOnApproval> approval=  repository.getProductByProductOwner(userId,status);
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
    	if(approval.size()>0) {
    		approval.forEach((p)->{
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	});
    		data.put("approval", approval);
    apiResponse.setMessage("Approval Found");
    apiResponse.setStatus(true);
    apiResponse.setData(data);
    	}else {
    		 apiResponse.setMessage("Approval Not Found");
    		    apiResponse.setStatus(false);
    		   
    	}
    	
        return apiResponse;
       
    }

    public ApiResponse getApprovalById(Long id) {
    	Optional<ProductOnApproval> app= repository.getProductByID(id);
    	ApiResponse apiResponse=new ApiResponse();
    	ProductOnApproval p=new ProductOnApproval();
    	Map<String,Object> data=new HashMap<String,Object>();
    	if(app.isPresent()) {
    		p=app.get();
    		Optional<Product> p1=prodRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			p.setProduct(p1.get());
    		}
    	}
    	data.put("approval", p);
    	    apiResponse.setMessage("Approval Found");
    	    apiResponse.setStatus(true);
    	    apiResponse.setData(data);
        return apiResponse;
    }

    public ProductOnApproval createApproval(ProductOnApproval approval) {
     if(approval.getApprovalId()!=null || approval.getApprovalId()!=0) {
    		approval.setApprovoal_comment(approval.getApprovoal_comment());
    		approval.setApprovoedDate(LocalDateTime.now());
    		approval.setStatus(approval.getStatus());
    		System.out.println(approval.getProductId());
    		 Optional<Product> prod=prodRepository.findById(approval.getProductId());
    		
    		 if(prod.isPresent()) {
    			Product pa=prod.get();
    			 int pq=approval.getQuantity();
    			int npq= Integer.parseInt(pa.getQuntity())-pq;
    			pa.setQuntity(""+npq);
    			prodRepository.save(pa);
    			System.out.println(npq+""+pa.getQuntity());
    	    	
    			 
    		 }
    	}
	
      return repository.save(approval);
    }

    public ApiResponse ApprovedOrReject(UpdateBulk bulkupdate) {
    	ApiResponse apiResponse=new ApiResponse();
        Map<String,Object> data=new HashMap<String,Object>();
        List<Long> approvalId=bulkupdate.getIds();
        Random random = new Random();
        String  approvalMemoNumber=""+ 1000 + random.nextInt(9000);
        List<ProductOnApproval> list=new ArrayList<>();
        System.out.println(bulkupdate.getStatus());
        if(bulkupdate.getStatus().equals("Approved")) {
        approvalId.forEach((a)->{
            System.out.println(a);
            
        	 Optional<ProductOnApproval> prod=repository.findById(a);
        	 if(prod.isPresent()) {
        		 ProductOnApproval pa=prod.get();
        		 pa.setApprovoal_comment(bulkupdate.getComment());
        		 pa.setStatus(bulkupdate.getStatus());
        		 pa.setApprovoedDate(LocalDateTime.now());
        		 pa.setApprovalMemoId(approvalMemoNumber);
        		 repository.save(pa);
        		 list.add(pa);
        		
        	 }

        });
        }
        if(bulkupdate.getStatus().equals("Return")) {
            approvalId.forEach((a)->{
            	 Optional<ProductOnApproval> prod=repository.findById(a);
            	 if(prod.isPresent()) {
            		 ProductOnApproval pa=prod.get();
            		  Optional<Product> p1=prodRepository.findById(pa.getProductId());
                	  if(p1.isPresent()) {
                		  Product p3=p1.get();
                		  int nq=Integer.parseInt(p3.getQuntity())+pa.getQuantity();
                		  p3.setQuntity(""+nq);
                		  prodRepository.save(p3);
                	  }
                	  
            		 repository.delete(pa);
            		
            	 }

            });
            }
        System.out.println(list.size());
        if(list.size()>0) {
        	apiResponse.setStatus(true);
        	data.put("list", list);
        	apiResponse.setData(data);
        	apiResponse.setMessage("Product On Approval");
        	
        	
        }else {
        	apiResponse.setStatus(false);
        	apiResponse.setMessage("Product On Approval");
        	
        }
        
      return apiResponse;
       
    }

    public ApiResponse deleteApproval(Long id) {
	ApiResponse apiResponse=new ApiResponse();
      Map<String,Object> data=new HashMap<String,Object>();

      Optional<ProductOnApproval> app= repository.getProductByID(id);
      if(app.isPresent()) {
    	  
    	  ProductOnApproval p=app.get();
    	  Optional<Product> p1=prodRepository.findById(p.getProductId());
    	  if(p1.isPresent()) {
    		  Product p3=p1.get();
    		  int nq=Integer.parseInt(p3.getQuntity())+p.getQuantity();
    		  p3.setQuntity(""+nq);
    		  prodRepository.save(p3);
    	  }
    	  repository.delete(p);
    	  apiResponse.setStatus(true);
    	  apiResponse.setMessage("Product Delete from Approval");
      }else {
    	  apiResponse.setStatus(true);
    	    
      }
        return apiResponse;
    }
    
    public ApiResponse ReturnByTheUser(Long approvaId) {
    	ApiResponse apiResponse=new ApiResponse();
          Map<String,Object> data=new HashMap<String,Object>();

          Optional<ProductOnApproval> app= repository.getProductByID(approvaId);
          if(app.isPresent()) {
        	  ProductOnApproval p=app.get();
        	  p.setStatus("Return");
        	  p.setReturndate(LocalDateTime.now());
        	  
        	  repository.save(p);
        	  
        	  apiResponse.setStatus(true);
        	  apiResponse.setMessage("Product Return from Approval");
          }else {
        	 
        	    
          }
            return apiResponse;
        }
    public ApiResponse ReturnByAccept(Long approvaId) {
    	ApiResponse apiResponse=new ApiResponse();
          Map<String,Object> data=new HashMap<String,Object>();

          Optional<ProductOnApproval> app= repository.getProductByID(approvaId);
          if(app.isPresent()) {
        	  ProductOnApproval p=app.get();
        	  Optional<Product> product=prodRepository.findById(p.getProductId());
        	  if(product.isPresent()) {
        		  Product p1=product.get();
        		  p1.setQuntity(""+Integer.parseInt(p1.getQuntity())+p.getQuantity());
        		  prodRepository.save(p1);
        	  }
        	  repository.delete(p);
        	 
        	  apiResponse.setMessage("Product Return and Removed from approval List");
          }else {
        	  apiResponse.setStatus(true);
        	    
          }
            return apiResponse;
        }
        
    
}
