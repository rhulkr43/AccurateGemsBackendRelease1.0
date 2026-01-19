package com.pratham.Model;

import java.time.LocalDateTime;
import java.util.Set;

import com.pratham.DTO.UserDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="supiler")
public class Supiler {

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	 private String supiler_name;
	 private long supiler_id;
	 private String username;
		private String product_type;
		private String product_name;
       private boolean isActive;
    
       private long user_id;
       private String transferfrom;
       private String transferto;
       private String userCode;
       
       @Transient
       private User user;
       @Transient
       private User supiller;
       
   public String getUserCode() {
		return userCode;
	}



	public User getSupiller() {
	return supiller;
}



public void setSupiller(User supiller) {
	this.supiller = supiller;
}



	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}



public User getUser() {
		return user;
	}



	public String getTransferfrom() {
	return transferfrom;
}



public void setTransferfrom(String transferfrom) {
	this.transferfrom = transferfrom;
}



public String getTransferto() {
	return transferto;
}



public void setTransferto(String transferto) {
	this.transferto = transferto;
}



	public void setUser(User user) {
		this.user = user;
	}


@Column(name="access_date")
   	private LocalDateTime createddate=LocalDateTime.now();
       
		public String getProduct_type() {
	return product_type;
}



public void setProduct_type(String product_type) {
	this.product_type = product_type;
}



		public String getUsername() {
	return username;
}



public void setUsername(String username) {
	this.username = username;
}



		public String getUserName() {
	return username;
}



public long getUser_id() {
			return user_id;
		}



		public void setUser_id(long user_id) {
			this.user_id = user_id;
		}



public void setUserName(String username) {
	username = username;
}



		public String getProduct_name() {
			return product_name;
		}



		public LocalDateTime getCreateddate() {
			return createddate;
		}



		public void setCreateddate(LocalDateTime createddate) {
			this.createddate = createddate;
		}



		public long getSupiler_id() {
			return supiler_id;
		}



		public void setSupiler_id(long supiler_id) {
			this.supiler_id = supiler_id;
		}



		public boolean isActive() {
			return isActive;
		}



		public void setActive(boolean isActive) {
			this.isActive = isActive;
		}



		public void setProduct_name(String product_name) {
			this.product_name = product_name;
		}


		public Long getId() {
			return id;
		}


		public void setId(Long id) {
			this.id = id;
		}


		public String getSupiler_name() {
			return supiler_name;
		}


		public void setSupiler_name(String supiler_name) {
			this.supiler_name = supiler_name;
		}




		


		
	    
	    
}
