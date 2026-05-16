package com.certificate.certificate.entity;

import java.time.LocalDateTime;
import java.util.Map;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name="TB_CERTIFICATE")
public class Certicate {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	   private String no;
	   private Long userId;
	   private Long adminId;
	   private LocalDateTime createDatetime=LocalDateTime.now();
	   @Lob
	    private byte[] image;
	   @Lob
	    private byte[] image2;
	   @Lob
	    private byte[] QrCode;
	    
	    @Column(columnDefinition = "LONGTEXT")
	    private String  data;
	   public byte[] getImage2() {
			return image2;
		}
	   
	   public String descr;
	   
		public String getDescr() {
		return descr;
	}
	public void setDescr(String descr) {
		this.descr = descr;
	}
		public void setImage2(byte[] image2) {
			this.image2 = image2;
		}
		public byte[] getQrCode() {
			return QrCode;
		}
		public void setQrCode(byte[] qrCode) {
			QrCode = qrCode;
		}
		public Long getAdminId() {
			return adminId;
		}
		public void setAdminId(Long adminId) {
			this.adminId = adminId;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getNo() {
			return no;
		}
		public void setNo(String no) {
			this.no = no;
		}
		
		public Long getUserId() {
			return userId;
		}
		public void setUserId(Long userId) {
			this.userId = userId;
		}
		
		public LocalDateTime getCreateDatetime() {
			return createDatetime;
		}
		public void setCreateDatetime(LocalDateTime createDatetime) {
			this.createDatetime = createDatetime;
		}
		public byte[] getImage() {
			return image;
		}
		public void setImage(byte[] image) {
			this.image = image;
		}
		public String getData() {
			return data;
		}
		public void setData(String data) {
			this.data = data;
		}
		
		
	    
	    
	   
	 
}
