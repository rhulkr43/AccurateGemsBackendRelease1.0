package com.pratham.order.Service;

import com.pratham.order.Entity.Product;
import com.pratham.order.Entity.User;

public interface PriceServiceImp {
	
	public void updateUserProce(Product p,User id);
	public void updateTempAdminPrice(Product p,User id);

}
