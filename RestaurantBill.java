
import java.util.Scanner;

/**
* @author Wendy Katherin Gamba Perez
*/
// This program calculates the tax amount, tip amount and total of a bill. 
// Declaring the class. Every line of the code must be inside it. 
public class RestaurantBill 
{
  // Declaring the main method. Any code inside will be executed.
  public static void main(String[] args) { 
  
    // Declaring variables to store the tip. tax, meal and total bill amount. 
    double tip;
    double tax = 0.1;
    double meal;
    double totalBill;

    // create scanner object to read input
    Scanner keyboard = new Scanner(System.in); 
	
    // Prompt the user to enter bill amount. 
    System.out.print("Enter the bill amount: ");
    meal = keyboard.nextDouble();

    // Prompt the user to enter tip percentage. 
    System.out.print("Enter the tip percentage: ");
    tip = keyboard.nextDouble();

    // Make the math operations to calculate tax, tip and total bill. 
    tax = meal * tax;
    tip = (meal + tax) * (tip / 100);
    totalBill = meal + tax + tip; 

    // Output the values from the meal, tax, tip, and total bill operation math.  
    System.out.println("\nThe meal cost is: $"+ String.format ("%.2f", meal ));
    System.out.println("The tax amount is: $"+ String.format ("%.2f", tax ));
    System.out.println("The tip amount is: $"+ String.format ("%.2f", tip ));
    System.out.println("The total bill is: $"+ String.format ("%.2f", totalBill ));
  
    // Closed the keyboard to avoid any warning or leak. 
    keyboard.close();
    
  }   

}

