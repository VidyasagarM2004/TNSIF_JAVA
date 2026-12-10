package org.tnsif.cg.c2tc.oops;

public class ObjectDemo_FoodItem {

	//variable
	String name;
	double price;
	String category;
	void displayDetails()
	{
		System.out.println("Food Name:"+name);
		System.out.println("Price:"+price);
		System.out.println("Category:"+category);
		System.out.println("7----------");
	}
	public static void main(String args[]) {
		ObjectDemo_FoodItem item1=new ObjectDemo_FoodItem();
		item1.name="Beg Burger";
		item1.price=128.43;
		item1.category="Fast Food";
		ObjectDemo_FoodItem item2=new ObjectDemo_FoodItem();
		item2.name="pizza";
		item2.price=299;
		item2.category="Fast Food";
		item1.displayDetails();
		item2.displayDetails();
		
	}
}
