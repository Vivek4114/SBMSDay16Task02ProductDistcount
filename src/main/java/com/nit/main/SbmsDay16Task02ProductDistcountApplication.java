package com.nit.main;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.main.sbean.DiscountService;

@SpringBootApplication
public class SbmsDay16Task02ProductDistcountApplication {

	private final DiscountService DiscountService;

	SbmsDay16Task02ProductDistcountApplication(DiscountService DiscountService) {
		this.DiscountService = DiscountService;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try (ConfigurableApplicationContext ctx = SpringApplication
				.run(SbmsDay16Task02ProductDistcountApplication.class, args)) {
			DiscountService service = ctx.getBean("DiscountService", DiscountService.class);
			System.out.println("Enter The price of the Product : ");
			double amount = sc.nextDouble();
			System.out.println("Enter the Discount persentage : ");
			double discountedAmt = sc.nextDouble();
			double discount = service.applyDiscount(amount, discountedAmt);
			System.out.println("Discount Price is the : " + discount);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
