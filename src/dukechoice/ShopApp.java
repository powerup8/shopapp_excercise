package dukechoice;

public class ShopApp {

	public static void main(String[] args) {
		System.out.println("Welcome to Duke Choice App");
		Customer c1=new Customer();
		c1.name="pinky";
		System.out.println("Customer is "+" "+c1.name);
		double tax=0.2,total=0.0;
		Clothing item1=new Clothing();
		Clothing item2=new Clothing();
		Clothing[] items= {item1,item2};
		item1.description="Blue Jacket";
		item1.price=20.9;
		item1.size="M";
		item2.description="Orang T-Shirt";
		item2.price=10.5;
		item2.size="S";
		
		//System.out.println("Item 1"+","+item1.description+","+item1.price+","+item1.size);
		//System.out.println("Item 2"+","+item2.description+","+item2.price+","+item2.size);
		//total = (item1.price +(item2.price*2))*(1+tax);
		System.out.println("Total is"+" "+total);
		int measurent=3;
		switch(measurent) {
		case 1,2,3:
			c1.size="S";
			break;
		case 4,5,6:
			c1.size="M";
			break;	
		case 7,8,9:
			c1.size="L";
			break;
		default:
			c1.size="X";
		}
		for( Clothing item: items) {
			total=total+item.price;
		}
		System.out.println("Total =" + total);
		

	}

}
