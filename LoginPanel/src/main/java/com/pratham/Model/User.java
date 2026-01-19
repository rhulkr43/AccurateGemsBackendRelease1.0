package com.pratham.Model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.pratham.DTO.SupilerDTO;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.transaction.Transactional;

@Entity
@Table(name="users")
public class User {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;
	@Column(name="name")
	private String fullname;
	@Column(name="mobile")
	private String mobile;
	@Column(name="roles")
	private String role;
	@Column(name="created_Date")
	private LocalDateTime createddate=LocalDateTime.now();
	@Column(name="last_login")
	private LocalDateTime lastLogin;
	@Column(name="status")
	private String status;
	@Column(name="location")
	private String location;
	@Column(name="profilepic")
	private String profilepic;
	@Column(name="parent")
	private String vendorid;
	@Column(name="register_type")
	private String registerType;
	@Column(name="register_type_value")
	private String registerTypeValue;
	@Column(name="address")
	private String address;
	@Column(name="adharcard_pencard")
private String adharCardPencard;
	@Column(name="shop_name")
	private String shopName;
	
	@Column(name="token")
	private String token;
	
	@Transient
	private List<UploadType> permission=new ArrayList<UploadType>();
	
public List<UploadType> getPermission() {
		return permission;
	}
	public void setPermission(List<UploadType> permission) {
		this.permission = permission;
	}
public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
@Transient
private List<SupilerDTO> supiler;

	public List<SupilerDTO> getSupiler() {
	return supiler;
}
public void setSupiler(List<SupilerDTO> supiler) {
	this.supiler = supiler;
}
	public String getRegisterType() {
		return registerType;
	}
	public void setRegisterType(String registerType) {
		this.registerType = registerType;
	}
	public String getRegisterTypeValue() {
		return registerTypeValue;
	}
	public void setRegisterTypeValue(String registerTypeValue) {
		this.registerTypeValue = registerTypeValue;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getAdharCardPencard() {
		return adharCardPencard;
	}
	public void setAdharCardPencard(String adharCardPencard) {
		this.adharCardPencard = adharCardPencard;
	}
	public String getShopName() {
		return shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}
	public String getProfilepic() {
		return profilepic;
	}
	public void setProfilepic(String profilepic) {
		this.profilepic = profilepic;
	}
	public String getVendorid() {
		return vendorid;
	}
	public void setVendorid(String vendorid) {
		this.vendorid = vendorid;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public LocalDateTime getCreateddate() {
		return createddate;
	}
	public void setCreateddate(LocalDateTime createddate) {
		this.createddate = createddate;
	}
	public LocalDateTime getLastLogin() {
		return lastLogin;
	}
	public void setLastLogin(LocalDateTime lastLogin) {
		this.lastLogin = lastLogin;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	

}
