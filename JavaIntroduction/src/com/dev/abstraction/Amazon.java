package com.dev.abstraction;

public abstract class Amazon {
	private double amazonDiscount;
	public Amazon() {
		amazonDiscount=0.02;
	}
	public double getAmazonDiscount() {
		return amazonDiscount;
	}
	abstract void sellProduct(double price);
}

class AmazonSeller extends Amazon{
	private double sellerDiscount;
	public AmazonSeller(double sellerDiscount) {
		this.sellerDiscount=sellerDiscount;
	}
	
	void sellProduct(double price) {
		double sp=price-(price*(getAmazonDiscount()+sellerDiscount));
		System.out.println("final selling price:"+sp);
	}
	
}
