package com.nit.main.sbean;

import org.springframework.stereotype.Component;

@Component("DiscountService")
public class DiscountService {

	public double applyDiscount(double price, double discountPersentage) throws IllegalArgumentException{
		if(discountPersentage <= 100.0) {
		return price - (price * discountPersentage/100.0);
		}else {
			throw new IllegalArgumentException("Persentage should be less than 100");
		}
	}
}
