package com.pratham.product.DTO;

import java.util.List;
import java.util.stream.Collectors;

import com.pratham.product.Entity.Supiler;

public class SupplierWithProducts {
	 private long supiler_id;
	    private String supiler_name;
	    private String username;
	    private List<Supiler> products;

	    public SupplierWithProducts(long supiler_id, String supiler_name, String username, List<Supiler> list) {
	        this.supiler_id = supiler_id;
	        this.supiler_name = supiler_name;
	        this.username = username;
	        this.products = list;
	    }

	    @Override
	    public String toString() {
	        return "Supplier: " + supiler_name + ", Products: " + products.stream().map(Supiler::getProduct_name).collect(Collectors.toList());
	    }
	    
	    
}
