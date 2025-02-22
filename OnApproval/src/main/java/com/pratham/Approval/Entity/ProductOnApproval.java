package com.pratham.Approval.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Entity
@Table(name = "product_on_approval")
public class ProductOnApproval {

    @Id
    @Column(name="approvalId")
    private Long approvalId=generate10digitApprovalNumber();
    @Column(nullable = false)
    private Double price;
    private long remiderdays;
    
    private int quantity;
    @Transient
    Product product;
    @Column(nullable = false)
    private String customerName;
    @Column(nullable = false)
    private Long  userId;
    private Long productId;
    private Long  productUserId;
    @Column(nullable = true)
   private String approvalMemoId;
   
    
    

    public String getApprovalMemoId() {
	return approvalMemoId;
}

public void setApprovalMemoId(String approvalMemoId) {
	this.approvalMemoId = approvalMemoId;
}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public long getRemiderdays() {
		return remiderdays;
	}

	public void setRemiderdays(long remiderdays) {
		this.remiderdays = remiderdays;
	}

	@Column(nullable = false)
    private LocalDateTime approvalDate=LocalDateTime.now();
	private LocalDateTime approvoedDate;
	private String  approvoal_comment;
	private String requestor_comment;
	@Column(nullable = true)
    private LocalDateTime returndate;
	
    @Column(nullable = false)
    private String status; // e.g., PENDING, APPROVED, REJECTED

    // Getters and Setters

   

	public Long getProductUserId() {
		return productUserId;
	}

	public LocalDateTime getReturndate() {
		return returndate;
	}

	public void setReturndate(LocalDateTime returndate) {
		this.returndate = returndate;
	}

	public Long getApprovalId() {
		return approvalId;
	}

	public void setApprovalId(Long approvalId) {
		this.approvalId = approvalId;
	}

	public LocalDateTime getApprovoedDate() {
		return approvoedDate;
	}

	public void setApprovoedDate(LocalDateTime approvoedDate) {
		this.approvoedDate = approvoedDate;
	}

	public String getApprovoal_comment() {
		return approvoal_comment;
	}

	public void setApprovoal_comment(String approvoal_comment) {
		this.approvoal_comment = approvoal_comment;
	}

	public String getRequestor_comment() {
		return requestor_comment;
	}

	public void setRequestor_comment(String requestor_comment) {
		this.requestor_comment = requestor_comment;
	}

	public void setProductUserId(Long productUserId) {
		this.productUserId = productUserId;
	}


	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDateTime getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(LocalDateTime approvalDate) {
        this.approvalDate = approvalDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

public long generate10digitApprovalNumber() {
	 Random random = new Random();
     long randomNumber = 10000L + (long)(random.nextDouble() * 90000L); // Ensure it's 10 digits
    return randomNumber;
}
}
