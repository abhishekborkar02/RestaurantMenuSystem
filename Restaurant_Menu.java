package com.my_java_projects;

import java.util.Scanner;

public class Restaurant_Menu
{
	Scanner sc=new Scanner(System.in);
     
	static int dis=0;
	int bill=0;
	int qty=0;
	static int totBill;
	
	void orderMenu()
	{
		System.out.print("plese Enter you choice: ");
		int choice=Integer.parseInt(sc.nextLine());
		

		switch(choice)
		{
		case 1:
			System.out.println();
			System.out.println("===============================================");
			System.out.println("                STARTER MENU                   ");
			System.out.println("===============================================");
			System.out.println("No.  Item                          Price(₹)");
			System.out.println("-----------------------------------------------");
			System.out.println("1.  SOUP                           ₹80");
			System.out.println("2.  PANNER TIKKA                   ₹120");
			System.out.println("3.  VEG MANCHURIAN                 ₹100");
			System.out.println("4.  Spring Rolls                   ₹110");
			System.out.println("5.  Hakka Noodles                  ₹150");
			System.out.println("6.  Chilli Paneer                  ₹140");
			System.out.println("=================================================");
			System.out.println();
			
			System.out.print("Enter your Choice: ");
	     	int starterChoice=Integer.parseInt(sc.nextLine());
			
			
			switch(starterChoice)
			{	
			case 1:
				System.out.println();
		        System.out.println("You selected: SOUP (₹80)");
		        System.out.print("please enter Qunatity : ");
		     
		        qty=Integer.parseInt(sc.nextLine());
		        bill=qty*80;
		        totBill+=bill;
		        System.out.println();
		        System.out.println("your bill for soup item: "+bill);
		        System.out.println();
		        System.out.println("---------------------------------------------");		 
		        break;
		   
			case 2:
				System.out.println();
		        System.out.println("You selected: Paneer Tikka (₹120)");
		        System.out.print("please enter Qunatity :  ");
		     
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*120;
			     totBill+=bill;
			     System.out.println();
			      System.out.println("your bill for Panner Tikka item: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
			     break;
			
			case 3:
				System.out.println();
		        System.out.println("You selected: VEG MANCHURIAN (₹100)");
		        System.out.print("please enter Qunatity : ");	   
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*100;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for VEG MANCHURIAN item: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
		        break;
			case 4:
				System.out.println();
		        System.out.println("You selected: Spring Rolls (₹110)");
		        System.out.print("please enter Qunatity : ");	   
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*110;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Spring Rolls item: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
		        break;
			case 5:
				System.out.println();
		        System.out.println("You selected : Hakka Noodles (₹150)");
		        System.out.print("please enter Qunatity : ");	   
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*150;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Hakka Noodles item: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
		        break;
			case 6:
				System.out.println();
		        System.out.println("You selected:  Chilli Paneer (₹140)");
		        System.out.print("please enter Qunatity : ");	   
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*140;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Chilli Paneer item: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
		        break;
		        
			  default:
		            System.out.println("Invalid Starter choice please choice(1-3)!");
		         break;
		         
		     }
			Restaurant_Menu	obj= new Restaurant_Menu();
			obj.meth4();
		     break;
			
		case 2:
			System.out.println();
			System.out.println("===============================================");
			System.out.println("                MAIN COURSE MENU               ");
			System.out.println("===============================================");
			System.out.println("No.  Item                              Price(₹)");
			System.out.println("-----------------------------------------------");
			System.out.println("1.  VEG BIRYANI                          ₹180");
			System.out.println("2.  PANNER BUTTER MASALA WITH ROTI       ₹300");
			System.out.println("3.  DAL TADKA WITH RICE                  ₹150");
			System.out.println("4.  Mixed Vegetable Curry                ₹160");
			System.out.println("5.  Roti / Naan (per piece)              ₹30");
			System.out.println("6.  Chicken Biryani                      ₹250");
			System.out.println("7   Jeera Rice                           ₹100");
			System.out.println("-----------------------------------------------");
			System.out.println();
		
			System.out.print("Enter Your Choice:  ");
			int Mcoursechoice=Integer.parseInt(sc.nextLine());
			
			switch(Mcoursechoice)
			{
			case 1:
				System.out.println();
				System.out.println("You Selected Veg Biryani ₹180");
				 System.out.print("please enter Qunatity :  ");
			
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*180;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Veg Biryani: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
				break;
			case 2:
				System.out.println();
				System.out.println("you selected panner butter masala with roti ₹300");
				 System.out.print("please enter Qunatity : ");
				
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*300;
			      totBill+=bill;
			      System.out.println();
			      System.out.println("your bill for panner butter masala with roti item: "+bill);
			      System.out.println();
			      System.out.println("---------------------------------------------");
				break;
			case 3:
				System.out.println("you selected dal tadka with rice ₹150");
				 System.out.print("please enter Qunatity : ");
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*150;
			        totBill+=bill;
			        System.out.println();
			         System.out.println("your bill for dal tadka with rice item: "+bill);
			        System.out.println();
			        System.out.println("---------------------------------------------");
				break;
			case 4:
				System.out.println();
				System.out.println("You Selected Mixed Vegetable Curry   ₹160");
				 System.out.print("please enter Qunatity :  ");
			
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*160;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Mixed Vegetable Curry: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
				break;
			case 5:
				System.out.println();
				System.out.println("You Selected   Roti / Naan (per piece)  ₹30");
				 System.out.print("please enter Qunatity :  ");
				
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*30;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Roti / Naan: "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
				break;
			case 6:
				System.out.println();
				System.out.println("You Selected Chicken Biryani  ₹250");
				 System.out.print("please enter Qunatity :  ");
			
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*250;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Chicken Biryani : "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
				break;
			case 7:
				System.out.println();
				System.out.println("You Selected  Jeera Rice   ₹100");
				 System.out.print("please enter Qunatity :  ");
				
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*100;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for  Jeera Rice  : "+bill);
			     System.out.println();
			     System.out.println("---------------------------------------------");
				break;
			default:
	            System.out.println("Invalid Main course  choice!  please choice(1-3)");
	            break;
				
			}
			Restaurant_Menu	obj2= new Restaurant_Menu();
			obj2.meth4();
			break;
	
		case 3:
			System.out.println();
			System.out.println("===============================================");
			System.out.println("                DESSERTS MENU                  ");
			System.out.println("===============================================");
			System.out.println("No.  Item                              Price(₹)");
			System.out.println("-----------------------------------------------");
			System.out.println("1.  ICE CREAM                               ₹90");
			System.out.println("2.  GILAB JAMUN                             ₹120");
			System.out.println("3.  CHOCOLATE PASTRY                        ₹150");
			System.out.println("4.  Rasgulla (2 pcs)                        ₹80");
			System.out.println("5.  Chocolate Brownie                       ₹120 ");
			System.out.println("6.  Jalebi (4 pcs)                          ₹70");
			System.out.println("7.  Kulfi                                   ₹110");
			System.out.println("------------------------------------------------");
			System.out.println();
			 
			
			System.out.print("Enter your Choice: ");
		   int dessertChoice = Integer.parseInt(sc.nextLine());
			    
			
			switch(dessertChoice)
			{
			case 1:
				System.out.println();
				System.out.println("you Selected Ice Cream ₹90");
				 System.out.print("please enter Qunatity :  ");
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*90;
			        totBill+=bill;
			        System.out.println();
			         System.out.println("your bill for Ice Cream item: "+bill);
			         System.out.println("---------------------------------------------");
			        System.out.println();
				break;
			case 2:
				System.out.println();
				System.out.println("you Selected gulab Jamun ₹120");
				 System.out.print("please enter Qunatity : ");
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*120;
			        totBill+=bill;
			        System.out.println();
			         System.out.println("your bill for gulab Jamun item: "+bill);
			        System.out.println();
			        System.out.println("---------------------------------------------");
				break;
			case 3:
				System.out.println();
				System.out.println("you selected Chocolate Pastry - ₹150");
				 System.out.print("please enter Qunatity : ");
				 System.out.println();
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*150;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Chocolate Pastry item: "+bill);
			      System.out.println();
			      System.out.println("---------------------------------------------");
				break;
			case 4:
				System.out.println();
				System.out.println("you selected Rasgulla (2 pcs)     ₹80");
				 System.out.print("please enter Qunatity : ");
				 System.out.println();
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*80;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for  Rasgulla item: "+bill);
			      System.out.println();
			      System.out.println("---------------------------------------------");
				break;
			case 5:
				System.out.println();
				System.out.println("you selected  Chocolate Brownie   - ₹120");
				 System.out.print("please enter Qunatity : ");
				 System.out.println();
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*120;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for  Chocolate Brownie  item: "+bill);
			      System.out.println();
			      System.out.println("---------------------------------------------");
				break;
			case 6:
				System.out.println();
				System.out.println("you selected Jalebi (4 pcs)    - ₹70");
				 System.out.print("please enter Qunatity : ");
				 System.out.println();
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*70;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for Jalebi  item: "+bill);
			      System.out.println();
			      System.out.println("---------------------------------------------");
				break;
			case 7:
				System.out.println();
				System.out.println("you selected  Kulfi    - ₹110");
				 System.out.print("please enter Qunatity : ");
				 System.out.println();
		         qty=Integer.parseInt(sc.nextLine());
		         bill=qty*110;
			     totBill+=bill;
			     System.out.println();
			     System.out.println("your bill for  Kulfi    item: "+bill);
			      System.out.println();
			      System.out.println("---------------------------------------------");
				break;
			default:
	            System.out.println("Invalid Desserts choice! please choice(1-7)");
	            break;
			 }
			Restaurant_Menu	obj4= new Restaurant_Menu();
			obj4.meth4();
			break;
	    default:
     	System.out.println("please Enter choice between 1 to 3: ");
		break;
	  }
	
	   
		
		
		
    }
	
	void title()
	{
		System.out.println();
		System.out.println("===============================================");
		System.out.println("---@--WELCOME TO THE ABHISHEK RESTAURANT--@----\n"
				           + " Serving Love with Every Bite ❤");
		System.out.println("===============================================");
	    System.out.println();
		
	    System.out.println(" WE OFFER 3 delicious categories:");
	    System.out.println(" 1. STARTERS");
	    System.out.println(" 2. MAIN COURSE");
	    System.out.println(" 3. DESSERTS");
	    System.out.println();
	}
	void finalBill()
	{
		//int i=1;
		
		if(totBill>500)
		{
			 dis=totBill*10/100;
			System.out.println("you saved ₹: "+dis);
		}
		else
		{
			System.out.println("if you want Discount, order more than Rs: "+(500-totBill));
		}
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println("===================================================");
		System.out.println("                      FINAL BILL                   ");
		System.out.println("===================================================");
		System.out.println();
		//System.out.println("------------------------------------------------");
	
		//System.out.println(" Items Ordered:" + qty +"*"+i +"="+ bill);
		//System.out.println("---------------------------------------------------");
		System.out.println("Total Amount:                       ₹" + totBill);
		System.out.println("Discount: (10%):                    ₹" + dis);
		System.out.println("---------------------------------------------------");
		System.out.println();
		System.out.println("Final Payable Amount:               ₹" + (totBill - dis));
		System.out.println();
		System.out.println("---------------------------------------------------");
		System.out.println("you saved                           ₹"+( dis=totBill*10/100));
		System.out.println("---------------------------------------------------");
		System.out.println("Thank you for visiting Abhishek Restaurant !!!!    ");
		System.out.println("              @ please visit Again @               ");
		System.out.println("====================================================");
	}
	
	void meth4()
	{
		int choice;
	
	        do {
	            System.out.println("  Do you want to order again??? ");
	            System.out.println("  Press 1 for starters ");
	            System.out.println("  Press 2 for main course ");
	            System.out.println("  Press 3 for desserts ");
	            System.out.println("  Press 4 for Exit  & Generate Bill  ");
	            System.out.println();
	            System.out.print("Enter your choice: ");
                choice=Integer.parseInt(sc.nextLine());
              
	            switch (choice) {
	                case 1:
	                	System.out.println();
	                    System.out.println("You Selected Starters. Please Choose One: "); 
	                    System.out.println();
	                    System.out.println("-------------------------------------------");
	                	System.out.println("No.  Item                Price(₹)");
	                    System.out.println("--------------------------------------------");
	        			System.out.println("1.  SOUP                  ₹80");
	        			System.out.println("2.  PANNER TIKKA          ₹120");
	        			System.out.println("3.  VEG MANCHURIAN        ₹100");
	        			System.out.println("4.  Spring Rolls          ₹110");
	        			System.out.println("5.  Hakka Noodles         ₹150");
	        			System.out.println("6.  chilli panner         ₹140");
	        			// System.out.println("---------------------------------------------");
	        			System.out.println();
	        			
	        			System.out.print("Enter your Choice: ");
	        		
	        			int starterChoice=Integer.parseInt(sc.nextLine());
	        			
	        			
	        			switch(starterChoice)
	        			{
	        			case 1:
	        				System.out.println();
	        		        System.out.println("You selected: SOUP (₹80)");
	        		        System.out.print("please enter Qunatity : ");
	        		     
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*80;
	        		        totBill+=bill;
	        		        System.out.println();
	        		         System.out.println("your bill for soup item: "+bill);
	        		         System.out.println("your current bill till now: "+totBill);
	        		         System.out.println();
	        		        System.out.println("---------------------------------------------");
	        		   break;
	        		   
	        			case 2:
	        				System.out.println();
	        		        System.out.println("You selected: Paneer Tikka (₹120)");
	        		        System.out.print("please enter Qunatity :  ");
	        		     
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*120;
	        			      totBill+=bill;
	        			      System.out.println();
	        			      System.out.println("your bill for panner tikka item: "+bill);
	        			      System.out.println("your current bill till now: "+totBill);
	        			      System.out.println();
	        			     System.out.println("---------------------------------------------");
	        			     break;
	        			
	        			case 3:
	        				System.out.println();
	        		        System.out.println("You selected: VEG MANCHURIAN (₹100)");
	        		        System.out.print("please enter Qunatity : ");
	        		   
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*100;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for VEG MANCHURIAN item: "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        		        break;
	        			case 4:
	        				System.out.println();
	        		        System.out.println("You selected: Spring Rolls (₹110)");
	        		        System.out.print("please enter Qunatity : ");	   
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*110;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for Spring Rolls item: "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        		        break;
	        			case 5:
	        				System.out.println();
	        		        System.out.println("You selected:Hakka Noodles (₹150)");
	        		        System.out.print("please enter Qunatity : ");	   
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*150;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for hakka Noodles item: "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        		        break;
	        			case 6:
	        				System.out.println();
	        		        System.out.println("You selected:  Chilli Paneer (₹140)");
	        		        System.out.print("please enter Qunatity : ");	   
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*140;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for Chilli Paneer item: "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        		        break;
	        		    default:
	        		            System.out.println("Invalid Starter choice please choice(1-3)!");
	        		         break;
	        		         
	        		     }
	                    break;
	                case 2:
	               
	                    System.out.println();
	                	System.out.println("You Selected Main Course Please Choose one menu: ");
	                    System.out.println();
	                    System.out.println("-------------------------------------------------");
	                	System.out.println("No.  Item                                Price(₹)");
	                    System.out.println("-------------------------------------------------");
	                	System.out.println("1.  VEG BIRYANI                          ₹180");
	        			System.out.println("2.  PANNER BUTTER MASALA WITH ROTI       ₹300");
	        			System.out.println("3.  DAL TADKA WITH RICE                  ₹150");
	        			System.out.println("4.  Mixed Vegetable Curry                ₹160");
	        			System.out.println("5.  Roti / Naan (per piece)              ₹30");
	        			System.out.println("6.  Chicken Biryani                      ₹250");
	        			System.out.println("7   Jeera Rice                           ₹100");
	        			// System.out.println("------------------------------------------------");
	        			System.out.println();
	        			System.out.print("Enter Your Choice: ");
	        			int Mcoursechoice=Integer.parseInt(sc.nextLine());
	        			
	        			switch(Mcoursechoice)
	        			{
	        			case 1:
	        				System.out.println();
	        				System.out.println("You Selected VEG BIRYANI ₹180");
	        				 System.out.print("please enter Qunatity :  ");
	        			
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*180;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for VEG BIRYANI item: "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        				break;
	        			case 2:
	        				System.out.println();
	        				System.out.println("you selected panner butter masala with roti ₹300");
	        				 System.out.print("please enter Qunatity : ");
	        			
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*300;
	        			      totBill+=bill;
	        			      System.out.println();
	        			      System.out.println("your bill for panner butter masala with roti item: "+bill);
	        			      System.out.println("your current bill till now: "+totBill);
	        			      System.out.println();
	        			      System.out.println("---------------------------------------------");
	        				break;
	        			case 3:
	        				System.out.println();
	        				System.out.println("you selected dal tadka with rice ₹150");
	        				 System.out.print("please enter Qunatity : ");
	        			
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*150;
	        			        totBill+=bill;
	        			        System.out.println();
	        			         System.out.println("your bill for dal tadka with rice item: "+bill);
	        			         System.out.println("your current bill till now: "+totBill);
	        			         System.out.println();
	        			        System.out.println("---------------------------------------------");
	        				break;
	        			case 4:
	        				System.out.println();
	        				System.out.println("You Selected Mixed Vegetable Curry   ₹160");
	        				 System.out.print("please enter Qunatity :  ");
	        				
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*160;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for Mixed Vegetable Curry: "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        		         System.out.println();
	        			     System.out.println("---------------------------------------------");
	        				break;
	        			case 5:
	        				System.out.println();
	        				System.out.println("You Selected   Roti / Naan (per piece)  ₹30");
	        				 System.out.print("please enter Qunatity :  ");
	        				
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*30;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for Roti / Naan: "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        				break;
	        			case 6:
	        				System.out.println();
	        				System.out.println("You Selected Chicken Biryani  ₹250");
	        				 System.out.print("please enter Qunatity :  ");
	        				
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*250;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for Chicken Biryani : "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        				break;
	        			case 7:
	        				System.out.println();
	        				System.out.println("You Selected  Jeera Rice   ₹100");
	        				 System.out.print("please enter Qunatity :  ");
	        			
	        		         qty=Integer.parseInt(sc.nextLine());
	        		         bill=qty*100;
	        			     totBill+=bill;
	        			     System.out.println();
	        			     System.out.println("your bill for  Jeera Rice  : "+bill);
	        			     System.out.println("your current bill till now: "+totBill);
	        			     System.out.println();
	        			     System.out.println("---------------------------------------------");
	        				break;
	        			default:
	        	            System.out.println("Invalid Main course  choice!  please choice(1-7)");
	        	            break;
	        				
	        			}
	                    break;
	                case 3:
	                	System.out.println();
	                	System.out.println("You selected Desserts. Please choose one:     ");
	                	System.out.println();
	                	System.out.println("-------------------------------------------------");
		                System.out.println("No.  Item                                Price(₹)");
		                System.out.println("-------------------------------------------------");
	                	System.out.println("1.  ICE CREAM                            ₹90");
	         			System.out.println("2.  GILAB JAMUN                          ₹120");
	         			System.out.println("3.  CHOCOLATE PASTRY                     ₹150");
	         			System.out.println("4.  Rasgulla (2 pcs)                     ₹80");
	        			System.out.println("5.  Chocolate Brownie                    ₹120 ");
	        			System.out.println("6.  Jalebi (4 pcs)                       ₹70");
	        			System.out.println("7.  Kulfi                                ₹110");
	         			//System.out.println("---------------------------------------------");
	     			    System.out.println();
	     			    
	     			    System.out.print("Enter your choice: ");
	     			   int dessertChoice = Integer.parseInt(sc.nextLine());
	     			    System.out.println();
	     			
	     			switch(dessertChoice)
	     			{
	     			case 1:
	     				System.out.println();
	    				System.out.println("You Selected Ice Cream ₹90");
	    				 System.out.print("Please Enter Qunatity :  ");
	    				
	    		         qty=Integer.parseInt(sc.nextLine());
	    		         bill=qty*90;
	    			        totBill+=bill;
	    			        System.out.println();
	    			         System.out.println("your bill for Ice Cream item: "+bill);
	    			         System.out.println("your current bill till now: "+totBill);
	    			         System.out.println();
	    			         System.out.println("---------------------------------------------");
	    			        System.out.println();
	    				break;
	    			case 2:
	    				System.out.println();
	    				System.out.println("You Selected Gulab Jamun ₹120");
	    				 System.out.print("please enter Qunatity : ");
	    		
	    		         qty=Integer.parseInt(sc.nextLine());
	    		         bill=qty*120;
	    			        totBill+=bill;
	    			        System.out.println();
	    			         System.out.println("your bill for Gulab Jamun item: "+bill);
	    			         System.out.println("your current bill till now: "+totBill);
	    			         System.out.println();
	    			        System.out.println("---------------------------------------------");
	    				break;
	    			case 3:
	    				System.out.println();
	    				System.out.println("You Selected Chocolate Pastry - ₹150");
	    				 System.out.print("please enter Qunatity : ");
	    			
	    		         qty=Integer.parseInt(sc.nextLine());
	    		         bill=qty*150;
	    			        totBill+=bill;
	    			        System.out.println();
	    			         System.out.println("your bill for Chocolate Pastry item: "+bill);
	    			         System.out.println("your current bill till now: "+totBill);
	    			         System.out.println();
	    			        System.out.println("---------------------------------------------");
	    				break;
	    			case 4:
	    				System.out.println();
	    				System.out.println("you selected Rasgulla (2 pcs)     ₹80");
	    				 System.out.print("please enter Qunatity : ");
	    				 System.out.println();
	    		         qty=Integer.parseInt(sc.nextLine());
	    		         bill=qty*80;
	    			     totBill+=bill;
	    			     System.out.println();
	    			     System.out.println("your bill for  Rasgulla item: "+bill);
	    			     System.out.println("your current bill till now: "+totBill);
	    			      System.out.println();
	    			      System.out.println("---------------------------------------------");
	    				break;
	    			case 5:
	    				System.out.println();
	    				System.out.println("you selected  Chocolate Brownie   - ₹120");
	    				 System.out.print("please enter Qunatity : ");
	    				 System.out.println();
	    		         qty=Integer.parseInt(sc.nextLine());
	    		         bill=qty*120;
	    			     totBill+=bill;
	    			     System.out.println();
	    			     System.out.println("your bill for  Chocolate Brownie  item: "+bill);
	    			     System.out.println("your current bill till now: "+totBill);
	    			      System.out.println();
	    			      System.out.println("---------------------------------------------");
	    				break;
	    			case 6:
	    				System.out.println();
	    				System.out.println("you selected Jalebi (4 pcs)    - ₹70");
	    				 System.out.print("please enter Qunatity : ");
	    				 System.out.println();
	    		         qty=Integer.parseInt(sc.nextLine());
	    		         bill=qty*70;
	    			     totBill+=bill;
	    			     System.out.println();
	    			     System.out.println("your bill for Jalebi  item: "+bill);
	    			     System.out.println("your current bill till now: "+totBill);
	    			      System.out.println();
	    			      System.out.println("---------------------------------------------");
	    				break;
	    			case 7:
	    				System.out.println();
	    				System.out.println("you selected  Kulfi    - ₹110");
	    				 System.out.print("please enter Qunatity : ");
	    				 System.out.println();
	    		         qty=Integer.parseInt(sc.nextLine());
	    		         bill=qty*110;
	    			     totBill+=bill;
	    			     System.out.println();
	    			     System.out.println("your bill for  Kulfi    item: "+bill);
	    			     System.out.println("your current bill till now: "+totBill);
	    			      System.out.println();
	    			      System.out.println("---------------------------------------------");
	    				break;
	     			default:
	     	            System.out.println("Invalid Desserts choice! please choice(1-7)");
	     	            break;
	     			}
	              
	            }

	        } while (choice != 4);
	    }
	



   public static void main(String[] args)
   {
	   Restaurant_Menu obj=new Restaurant_Menu();
	   obj.title();
	   obj.orderMenu();
	   obj.finalBill();
	   
  }
}

