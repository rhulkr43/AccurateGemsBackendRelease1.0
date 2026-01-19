package com.pratham.product.DTO;

import java.util.List;

public class SupplierProductsDTO {
	 private Long supiler_id;
	    private String supiler_name;
	    private List<String> product_names;

	    public SupplierProductsDTO(Long supiler_id, String supiler_name, List<String> product_names) {
	        this.supiler_id = supiler_id;
	        this.supiler_name = supiler_name;
	        this.product_names = product_names;
	    }

		public Long getSupiler_id() {
			return supiler_id;
		}

		public void setSupiler_id(Long supiler_id) {
			this.supiler_id = supiler_id;
		}

		public String getSupiler_name() {
			return supiler_name;
		}

		public void setSupiler_name(String supiler_name) {
			this.supiler_name = supiler_name;
		}

		public List<String> getProduct_names() {
			return product_names;
		}

		public void setProduct_names(List<String> product_names) {
			this.product_names = product_names;
		}
	    
	    
}
