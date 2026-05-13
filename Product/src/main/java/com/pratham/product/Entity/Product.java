package com.pratham.product.Entity;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;

import com.pratham.product.DTO.ShapeDTO;
import com.pratham.product.DTO.UserDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
public class Product {
	@Id
	@Column(name = "id")
	private Long id;
@Transient
private String customerId;

	@Column(name = "imagename")
	private String Imagename;
	@Column(name = "backImagename")
	private String backImagename;
	@Column(name = "product_category_type")
	private String productCategoryType;
	@Column(name = "ptype")
	
	
	private String ptype;
	@Column(name="qr_code")
	private byte[] qrCode;
	@Column(name = "ptypeValue")
	private String ptypeValue;
	@Column(name = "shape")
	private String shape;
	@Column(name = "tounch")
	
	private String tounch;
	@Column(name = "type")
	private String type;
	@Column(name = "productname")
	private String productname;
	
	@Column(name = "mukhi")
	private String mukhi;
	
	@Column(name = "kalamani")
	private String kalamani;
	
	@Column(name = "kalamaniless")
	private String kalamaniless;
	
	@Column(name = "ad")
	private String ad;
	@Column(name = "stone_admin_price")
	private String solitaireAdminPrice;
	@Column(name = "mini")
	private String mini;
	@Column(name = "miniless")
	private String miniless;
	
	@Column(name = "adless")
	private String adless;
	
	@Column(name = "mmsize")
	private String mmsize;
	
	@Column(name = "pweight")
	private String pweight;
	
	@Column(name = "netweight")
	private String netweight;
	@Column(name = "netweightless")
	private String netweightless;
	@Column(name = "price")
	private String price;
	@Column(name = "totalexpance")
	private String totalexpance;
	@Column(name = "quntity")
	private String quntity;
	@Column(name = "expance")
	private String expance;
	@Column(name = "expanceless")
	private String expanceless;
	
	@Column(name = "psize")
	private String psize;
	@Column(name = "psizevalue")
	private String psizevalue;
	@Column(name = "descr")
	private String descr;
	@Column(name = "cat")
	private String cat;
	@Column(name = "cat1")
	private String cat1;
	
	@Column(name = "cat2")
	private String cat2;
	@Column(name = "carat")
	private String carat;

	@Column(name = "carat_price")
	private String caratPrice;
	@Column(name = "gold")
	private String touch;
	
	@Column(name = "product_type")
	private String product_type;
	
	@Column(name = "cut")
	private String cut;
	@Column(name = "Fluorescence")
	private String Fluorescence;
	@Column(name = "making")
	private String making;
	
	@Column(name = "totalamount")
	private String totalamount;
	@Column(name = "isapproval")
	private String isapproval;
	
	@Column(name = "itemtype")
	private String itemtype;
	
	@Transient
	private ShapeDTO shapeObj;
	
	private String stone;
	private String stonePrice;
	private String solitaire;
	private String solitairePrice;
	
	public String getStone() {
		return stone;
	}

	public void setStone(String stone) {
		this.stone = stone;
	}

	public String getStonePrice() {
		return stonePrice;
	}

	public void setStonePrice(String stonePrice) {
		this.stonePrice = stonePrice;
	}

	public String getSolitaire() {
		return solitaire;
	}

	public void setSolitaire(String solitaire) {
		this.solitaire = solitaire;
	}

	public String getSolitairePrice() {
		return solitairePrice;
	}

	public void setSolitairePrice(String solitairePrice) {
		this.solitairePrice = solitairePrice;
	}

	@Column(name = "adminorder")
	private String adminorder;
	
	private String  adminprice;
	@Transient
	private String tempadminprice;


	public String getSolitaireAdminPrice() {
		return solitaireAdminPrice;
	}

	public void setSolitaireAdminPrice(String solitaireAdminPrice) {
		this.solitaireAdminPrice = solitaireAdminPrice;
	}

	public String getTempadminprice() {
		return tempadminprice;
	}

	public void setTempadminprice(String tempadminprice) {
		this.tempadminprice = tempadminprice;
	}

	public String getAdminorder() {
		return adminorder;
	}

	public void setAdminorder(String adminorder) {
		this.adminorder = adminorder;
	}

	public String getAdminprice() {
		return adminprice;
	}

	public void setAdminprice(String adminprice) {
		this.adminprice = adminprice;
	}

	public ShapeDTO getShapeObj() {
		return shapeObj;
	}

	public void setShapeObj(ShapeDTO shapeObj) {
		this.shapeObj = shapeObj;
	}

	public String getPtypeValue() {
		return ptypeValue;
	}

	public String getBackImagename() {
		return backImagename;
	}

	public void setBackImagename(String backImagename) {
		this.backImagename = backImagename;
	}

	public void setPtypeValue(String ptypeValue) {
		this.ptypeValue = ptypeValue;
	}

	public String getShape() {
		return shape;
	}

	public byte[] getQrCode() {
		return qrCode;
	}

	public void setQrCode(byte[] qrCode) {
		this.qrCode = qrCode;
	}

	public void setShape(String shape) {
		this.shape = shape;
	}

	@Column(name = "enhancement")
	private String enhancement;
	
	@Column(name = "createdon")
	private LocalDateTime createdDate=LocalDateTime.now();
	
	@Column(name = "createdBy")
	private String createdBy;
	
	@Transient
	private UserDTO productUser;
	



	
	
	
	
	

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public UserDTO getProductUser() {
		return productUser;
	}

	public void setProductUser(UserDTO productUser) {
		this.productUser = productUser;
	}

	public String getProductCategoryType() {
		return productCategoryType;
	}

	public void setProductCategoryType(String productCategoryType) {
		this.productCategoryType = productCategoryType;
	}

	public String getItemtype() {
		return itemtype;
	}

	public void setItemtype(String itemtype) {
		this.itemtype = itemtype;
	}

	public String getTotalamount() {
		return totalamount;
	}

	public void setTotalamount(String totalamount) {
		this.totalamount = totalamount;
	}

	public String getPsizevalue() {
		return psizevalue;
	}

	public void setPsizevalue(String psizevalue) {
		this.psizevalue = psizevalue;
	}

	public String getTotalexpance() {
		return totalexpance;
	}

	public void setTotalexpance(String totalexpance) {
		this.totalexpance = totalexpance;
	}

	public String getTounch() {
		return tounch;
	}

	public void setTounch(String tounch) {
		this.tounch = tounch;
	}

	public String getKalamani() {
		return kalamani;
	}

	public void setKalamani(String kalamani) {
		this.kalamani = kalamani;
	}

	public String getKalamaniless() {
		return kalamaniless;
	}

	public void setKalamaniless(String kalamaniless) {
		this.kalamaniless = kalamaniless;
	}

	public String getAd() {
		return ad;
	}

	public void setAd(String ad) {
		this.ad = ad;
	}

	public String getMini() {
		return mini;
	}

	public void setMini(String mini) {
		this.mini = mini;
	}

	public String getMiniless() {
		return miniless;
	}

	public void setMiniless(String miniless) {
		this.miniless = miniless;
	}

	public String getAdless() {
		return adless;
	}

	public void setAdless(String adless) {
		this.adless = adless;
	}

	

	public String getNetweight() {
		return netweight;
	}

	public void setNetweight(String netweight) {
		this.netweight = netweight;
	}

	public String getNetweightless() {
		return netweightless;
	}

	public void setNetweightless(String netweightless) {
		this.netweightless = netweightless;
	}

	public String getExpance() {
		return expance;
	}

	public void setExpance(String expance) {
		this.expance = expance;
	}

	public String getExpanceless() {
		return expanceless;
	}

	public void setExpanceless(String expanceless) {
		this.expanceless = expanceless;
	}

	public String getPsize() {
		return psize;
	}

	public void setPsize(String psize) {
		this.psize = psize;
	}

	public String getCarat() {
		return carat;
	}

	public void setCarat(String carat) {
		this.carat = carat;
	}

	public String getCaratPrice() {
		return caratPrice;
	}

	public void setCaratPrice(String caratPrice) {
		this.caratPrice = caratPrice;
	}

	public String getTouch() {
		return touch;
	}

	public void setTouch(String touch) {
		this.touch = touch;
	}

	public String getProduct_type() {
		return product_type;
	}

	public void setProduct_type(String product_type) {
		this.product_type = product_type;
	}

	public String getCut() {
		return cut;
	}

	public void setCut(String cut) {
		this.cut = cut;
	}

	public String getFluorescence() {
		return Fluorescence;
	}

	public void setFluorescence(String fluorescence) {
		Fluorescence = fluorescence;
	}

	public String getMaking() {
		return making;
	}

	public void setMaking(String making) {
		this.making = making;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCat() {
		return cat;
	}

	public void setCat(String cat) {
		this.cat = cat;
	}

	public String getCat1() {
		return cat1;
	}

	public void setCat1(String cat1) {
		this.cat1 = cat1;
	}

	public String getCat2() {
		return cat2;
	}

	public void setCat2(String cat2) {
		this.cat2 = cat2;
	}

	public String getIsapproval() {
		return isapproval;
	}

	public void setIsapproval(String isapproval) {
		this.isapproval = isapproval;
	}

	public String getEnhancement() {
		return enhancement;
	}

	public void setEnhancement(String enhancement) {
		this.enhancement = enhancement;
	}

	

	
	
	public String getPtype() {
		return ptype;
	}

	public void setPtype(String ptype) {
		this.ptype = ptype;
	}

	public String getPweight() {
		return pweight;
	}

	public void setPweight(String pweight) {
		this.pweight = pweight;
	}

	public String getQuntity() {
		return quntity;
	}

	public void setQuntity(String quntity) {
		this.quntity = quntity;
	}

	public String getProductname() {
		return productname;
	}

	public void setProductname(String productname) {
		this.productname = productname;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public String getImagename() {
		return Imagename;
	}

	public void setImagename(String imagename) {
		Imagename = imagename;
	}

	public String getMukhi() {
		return mukhi;
	}

	public void setMukhi(String mukhi) {
		this.mukhi = mukhi;
	}

	public String getMmsize() {
		return mmsize;
	}

	public void setMmsize(String mmsize) {
		this.mmsize = mmsize;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getDescr() {
		return descr;
	}

	public void setDescr(String descr) {
		this.descr = descr;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}


	
	

	
	
	
}
