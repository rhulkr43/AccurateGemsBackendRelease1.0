package com.pratham.product.DTO;


import java.time.LocalDateTime;
import java.util.List;

public class UserDTO {

    private Long id;
    private String fullname;
    private String mobile;
    private String role;
    private LocalDateTime createddate;
    private LocalDateTime lastLogin;
    private String status;
    private String location;
    private String profilepic;
    private String vendorid;
    private String registerType;
    private String registerTypeValue;
    private String address;
    private String adharCardPencard;
    private String shopName;
    private String token;

    private List<SupilerDTO> supiler;  // Use a DTO instead of Entity

    // ✅ Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public LocalDateTime getCreateddate() { return createddate; }
    public void setCreateddate(LocalDateTime createddate) { this.createddate = createddate; }

    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getProfilepic() { return profilepic; }
    public void setProfilepic(String profilepic) { this.profilepic = profilepic; }

    public String getVendorid() { return vendorid; }
    public void setVendorid(String vendorid) { this.vendorid = vendorid; }

    public String getRegisterType() { return registerType; }
    public void setRegisterType(String registerType) { this.registerType = registerType; }

    public String getRegisterTypeValue() { return registerTypeValue; }
    public void setRegisterTypeValue(String registerTypeValue) { this.registerTypeValue = registerTypeValue; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getAdharCardPencard() { return adharCardPencard; }
    public void setAdharCardPencard(String adharCardPencard) { this.adharCardPencard = adharCardPencard; }

    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public List<SupilerDTO> getSupiler() { return supiler; }
    public void setSupiler(List<SupilerDTO> supiler) { this.supiler = supiler; }
}
