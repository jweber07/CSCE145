//Jude Weber
import java.util.Scanner;
public class Homework2Game {

	public static void main(String[] args) {
	
		Scanner key = new Scanner(System.in);
		
		//primary variables used in loops and summarized at end
		String entree = null;
		String side = null;
		String pattiesSum = null;
		String drinkType = null;
		String sauce = null;
		String dressing = null;
		String sideDressing = null;
		
		System.out.println("Welcome to Burger Royale! May I take your order?");
		
		boolean entreeCheck = false;
		//"while" loops are used throughout to force the user to answer the questions in a manner that won't cause an error in the program
		while(entreeCheck == false) {
			System.out.println("ENTREE MENU: \tHamburger \tHot-Dog \tChicken-Sandwich \tSalad");
			System.out.print("Entree: ");
			entree = key.next();
			key.nextLine();
			
			//string comparison to check for equality between variable and desired answer
			if(entree.equalsIgnoreCase("hamburger")) {
				entreeCheck = true;
				boolean pattiesCheck = false;
				while(pattiesCheck == false) {
					System.out.println("How many patties would you like; 1, 2, or 3?");
					System.out.print("Number of Patties: ");
					int patties = key.nextInt();
					
					//numeric comparison + compound boolean expression
					if(patties <= 0 || patties >= 8) {
						System.out.println("You must be joking, right? Seriously, though.");
					}else if(patties == 1) {
						pattiesCheck = true;
						pattiesSum = "single";
					}else if(patties == 2) {
						pattiesCheck = true;
						pattiesSum = "double";
					}else if(patties == 3) {
						pattiesCheck = true;
						pattiesSum = "triple";
					}else {
						System.out.println("I'm sorry, but we can't use that many patties for a single burger.");
						pattiesCheck = false;
					}
				}//pattiesCheck is complete
				
			}else if(entree.equalsIgnoreCase("hot-dog")) {
				entreeCheck = true;
				entree = "hot dog";
			}else if(entree.equalsIgnoreCase("chicken-sandwich")) {
				entreeCheck = true;
				entree = "chicken sandwich";
			}else if(entree.equalsIgnoreCase("salad")) {
				entreeCheck = true;
 
				System.out.println("Would you like any dressing with that? (Enter \"yes\" or \"no\")");
				
				String answer = key.nextLine();
				
				if(answer.equalsIgnoreCase("yes")) 
				{
					boolean dressingCheck = false;
					while(dressingCheck == false) {
						System.out.println("We have italian, ranch, and thousand-island.");
						System.out.print("Dressing: ");
						dressing = key.nextLine();	
								
						if(dressing.equalsIgnoreCase("italian")) {
							dressingCheck = true;
						}else if(dressing.equalsIgnoreCase("ranch")) {
							dressingCheck = true;
						}else if(dressing.equalsIgnoreCase("thousand-island")) {
							dressingCheck = true;
							dressing = "thousand island";
						}else {
							System.out.println("I'm sorry. I'm not sure that I understand what dressing you want.");
						}
					}//dressingCheck is complete
					
				}//answer is complete
			}else {
				System.out.println("I'm sorry. I'm not sure I understand what you would like for your entree.");
			}//fail-safe is complete

		}//entreeCheck is complete
		
		boolean sideCheck = false;
		while(sideCheck == false) {
			System.out.println("SIDE MENU: \tFries \tSide-Salad \tChicken-Nuggets");
			System.out.print("Side: ");
			
			side = key.next();
			key.nextLine();
			
			if(side.equalsIgnoreCase("fries")) {
				sideCheck = true;
				System.out.println("Would you like any sauce with that? (Enter \"yes\" or \"no\")");

				String answer = key.nextLine();
				
				if(answer.equalsIgnoreCase("yes")){ 
					boolean sauceCheck = false;
					while(sauceCheck == false) {
						System.out.println("We have ketchup, honey-mustard, and barbeque.");
						System.out.print("Sauce: ");
						sauce = key.nextLine();	
						if(sauce.equalsIgnoreCase("ketchup")) {
							sauceCheck = true;
						}else if(sauce.equalsIgnoreCase("honey-mustard")) {
							sauceCheck = true;
							sauce = "honey mustard";
						}else if(sauce.equalsIgnoreCase("barbeque")) {
							sauceCheck = true;
						}else {
							System.out.println("I'm sorry. I'm not sure that I understand what sauce you want.");
						}
						
					}//sauceCheck is complete
					
				}//answer is complete
				
			}else if(side.equalsIgnoreCase("side-salad")) {
				sideCheck = true;
				side = "salad";
				
				System.out.println("Would you like any dressing with that? (Enter \"yes\" or \"no\")");

				String answer = key.nextLine();
				
				if(answer.equalsIgnoreCase("yes")){ 
					
					boolean sideDressingCheck = false;
					while(sideDressingCheck == false) {
						System.out.println("We have italian, ranch, and thousand-island.");
						System.out.print("Side Dressing: ");
						sideDressing = key.nextLine();	
						
						if(sideDressing.equalsIgnoreCase("italian")) {
							sideDressingCheck = true;
						}else if(sideDressing.equalsIgnoreCase("ranch")) {
							sideDressingCheck = true;
						}else if(sideDressing.equalsIgnoreCase("thousand-island")) {
							sideDressingCheck = true;
							sideDressing = "thousand island";
						}else {
							System.out.println("I'm sorry. I'm not sure that I understand.");
						}
					}//sideDressingCheck is complete
					
				}//answer is complete
			}else if(side.equalsIgnoreCase("chicken-nuggets")) {
				sideCheck = true;
				side = "chicken nuggets";
				System.out.println("Would you like any sauce with that? (Enter \"yes\" or \"no\")");

				String answer = key.nextLine();
				
				if(answer.equalsIgnoreCase("yes")){ 
					boolean sauceCheck = false;
					while(sauceCheck == false) {
						System.out.println("We have ketchup, honey-mustard, and barbeque.");
						System.out.print("Sauce: ");
						sauce = key.nextLine();	
						if(sauce.equalsIgnoreCase("ketchup")) {
							sauceCheck = true;
						}else if(sauce.equalsIgnoreCase("honey-mustard")) {
							sauceCheck = true;
							sauce = "honey mustard";
						}else if(sauce.equalsIgnoreCase("barbeque")) {
							sauceCheck = true;
							sauce = "barbeque sauce";
						}else {
							System.out.println("I'm sorry. I'm not sure that I understand.");
						}
						
					}//sauceCheck is complete
					
				}//answer is complete
				
			}else {
				System.out.println("I'm sorry. I'm not sure that I understand what you would like for your side.");
			}//fail-safe is complete
		
		}//sideCheck is complete
		
		System.out.println("Would you like a drink? (Enter \"yes\" or \"no\")");

		String answer = key.nextLine();
		boolean drink = false;
		if(answer.equalsIgnoreCase("yes")) {
			drink = true;
			
			if(drink == true) {
				boolean drinkCheck = false;
				while(drinkCheck == false) {
					System.out.println("Would you like a fountain-drink, milkshake, or smoothie?");
					System.out.print("Drink: ");
					drinkType = key.nextLine();
					
					if(drinkType.equalsIgnoreCase("fountain-drink")) {
						drinkCheck = true;
						drinkType = "fountain drink";
					} else if(drinkType.equalsIgnoreCase("milkshake")) {
						drinkCheck = true;
						
						boolean flavorCheck = false;
						while(flavorCheck == false) {
							System.out.println("Would you like chocolate, vanilla, or strawberry?");
							System.out.print("Flavor: ");
							String flavor = key.nextLine();
						
							if(flavor.equalsIgnoreCase("chocolate")) {
								flavorCheck = true;
								drinkType = "chocolate milkshake";
							}else if(flavor.equalsIgnoreCase("vanilla")) {
								flavorCheck = true;
								drinkType = "vanilla milkshake";
							}else if(flavor.equalsIgnoreCase("strawberry")) {
								flavorCheck = true;
								drinkType = "strawberry milkshake";
							}else {
								System.out.println("I'm sorry. I'm not sure that I understand what flavor of milkshake you want.");
							}
						}//milkshake flavorCheck is complete
					} else if(drinkType.equalsIgnoreCase("smoothie")) {
						drinkCheck = true;
						
						boolean flavorCheck = false;
						while(flavorCheck == false) {
							System.out.println("Would you like strawberry, blueberry, or banana?");
							System.out.print("Flavor: ");
							String flavor = key.nextLine();
							if(flavor.equalsIgnoreCase("strawberry")) {
								flavorCheck = true;
								drinkType = "strawberry smoothie";
							}else if(flavor.equalsIgnoreCase("blueberry")) {
								flavorCheck = true;
								drinkType = "blueberry smoothie";
							}else if(flavor.equalsIgnoreCase("banana")) {
								flavorCheck = true;
								drinkType = "banana smoothie";
							}else {
								System.out.println("I'm sorry. I'm not sure that I understand what flavor of smoothie you want.");
							}
							
						}//smoothie flavorCheck is complete
			
					}else {
						System.out.println("I'm sorry. I'm not sure that I understand what you want to drink.");
					}//fail-safe is complete
			
				}//drinkCheck is complete
			
			}//answer + drink boolean is complete
		}//different ending statements depending on whether the user ordered a burger and drink, just a drink, just a burger, or if none of the three statements apply to the user's order
		if(entree.equalsIgnoreCase("hamburger") && drink == true) {
			System.out.println("Alright, one "+pattiesSum+" "+entree+", a side of "+side+", and a "+drinkType+" coming up!");
		}else if(drink == true) {
			System.out.println("Alright, one "+entree+", a side of "+side+", and a "+drinkType+" coming up!");
		}else if(entree.equalsIgnoreCase("hamburger")) {
			System.out.println("Alright, one "+pattiesSum+" "+entree+" with a side of "+side+" coming up!");
		}else {
			System.out.println("Alright, one "+entree+" with a side of "+side+" coming up!");
		}
		
		if(dressing != null && sideDressing != null) {
			//this will print an alternate statement if the user ordered the same dressing for their entree and side
			if(dressing.equalsIgnoreCase(sideDressing)) {
				System.out.println("Oop! I almost forgot your two "+dressing+" dressing packets. I'll throw them in the bag for you.");
				System.exit(0);
			}
			System.out.println("Oop! I almost forgot your "+dressing+" dressing and "+sideDressing+" dressing. I'll throw them in the bag for you.");
		}else if(dressing != null && sauce != null) {
			System.out.println("Oop! I almost forgot your "+dressing+" dressing and "+sauce+". I'll throw them in the bag for you.");
		}else if(dressing != null) {
			System.out.println("Oop! I almost forgot your "+dressing+" dressing. I'll throw it in the bag for you.");
		}else if(sideDressing != null) {
			System.out.println("Oop! I almost forgot your "+sideDressing+" dressing. I'll throw it in the bag for you.");
		}else if(sauce != null) {
			System.out.println("Oop! I almost forgot your "+sauce+". I'll throw it in the bag for you.");
		}
	}
}	