package Package;

//Used to import scanner
import java.util.*;

//used to import map function
import java.util.Map.Entry;

//Extend from Flipkart2 which contains map function
public class FlipkartMap extends Flipkart2
{
	//initially total item will be 0
	 static int total;
	
	//to display the total no of items
	public static void display()
	{
		System.out.println("The list of items Availabe are below.....");
		
		//For iteration of the map to display the items
		//Flipkart --> name of the parent or first class
		//ekart --> object of the flipkart2 hashmap
		
		for(Entry<Integer, Flipkart> disp: ekart.entrySet())
		{
			//kart --> used to get the value form the hashmap and display the value
			Flipkart kart = disp.getValue();
			System.out.println("Product_id: "+kart.product_id+"\nProduct_name: "+kart.product_name+"\nPrice: "+kart.price+"\nBrand: "+kart.brand+"\nQuantity: "+kart.quantity+"\n");
		}
		System.out.println("----------------------------------------------------------------");
	}
	
	//	to display the item
	public static void buyItem()
	{
		int bill;
		System.out.println("Enter the product ID you want to purchase: ");
		Scanner sc = new Scanner(System.in);
		
		//get the product id
		int product_id = sc.nextInt();
		
		//if id == 11 the it will exit 
		if(product_id == 11)
		{
			System.out.println("You will exit now....");
		
		}
		
		//if id is greater than 11 or id is less than 0 then provide id not found
		else if(product_id > 11 || product_id < 0)
		{
			System.out.println("Product ID not found");
		}
		
		//else it will do operations
		else
		{
			System.out.println("Enter the units you want to buy: ");
			
			
			
			// used to get the no of units
			int units = sc.nextInt();
			System.out.println("-----------------------------------------------------------------");
			//for iteration of the product
			for(Entry<Integer,Flipkart> item: ekart.entrySet())
			{
				
				// s --> used to get the key value that is product_id
				int s = item.getKey();
				
				//fp --> used to get the value in the Flipkart that is brand ,quantity,name,price
				Flipkart fp = item.getValue();
				
				//if the key value is equal to the product
				if(s == product_id)
				{
								
					if(fp.quantity >= units)
					{
				/*	
					ekart.put(quantity, fp);
					
					for(Entry<Integer, Flipkart> disp: ekart.entrySet())
					{
						//kart --> used to get the value form the hashmap and display the value
						Flipkart kart = disp.getValue();
						System.out.println("Product_id: "+kart.product_id+"\nProduct_name: "+kart.product_name+"\nPrice: "+kart.price+"\nBrand: "+kart.brand+"\nQuantity: "+kart.quantity+"\n");
					}*/
						int quantity = fp.quantity - units;
											
					//ekart1 is new hashmap and it store the product id and otherr details in flipkart is in the object fp	
					ekart1.put(product_id, fp);
					System.out.println("\nRemaining Product: \n");
					for(Entry<Integer, Flipkart> disp: ekart1.entrySet())
					{
						//kart --> used to get the value form the hashmap and display the value
						Flipkart kart = disp.getValue();
						System.out.println("Product_id: "+kart.product_id+"\nProduct_name: "+kart.product_name+"\nPrice: "+kart.price+"\nBrand: "+kart.brand+"\nQuantity: "+(kart.quantity - units)+"\n");
					}
					System.out.println("--------------------------------------------------------------");
					//to give the bill we will multiple the no of units with the product price
					bill = units*fp.price;
					
					//to print the total amount we will add the bill amount to the total
					total = total + bill;
					
					System.out.println("\nTotal Bill\n");
					System.out.println("Product ID: "+fp.product_id+" Product name: "+fp.product_name+" Price: "+fp.price+" Brand: "+fp.brand+" Quantity: "+units);				
					System.out.println();
					System.out.println("Total: "+total);
					System.out.println("-----------------------------------------------------------------");
					
					}
					else
					{
						System.out.println("Insufficient Quantity");
					}
				}				
			
			}
			int discount;
			if(total >= 5000)
			{
				discount = total - 2000;
				System.out.println("Bill After Discount....\n");
				System.out.println("Discount: "+discount);
				System.out.println("-----------------------------------------------------------------");
			}
			
			else
			{
				//System.out.println(total);
			}
			System.out.println();
			
			
			
			buyItem();
		}
		
	}
}