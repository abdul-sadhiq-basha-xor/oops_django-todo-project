package oops;
import java.util.*;


class VendingMachine{
	 private HashMap<String, Double> items;  
	 private double balance; 
	
	 public VendingMachine() {
	        items = new HashMap<>();
	        items.put("Coke", 50.50);
	        items.put("Chips", 10.00);
	        items.put("Chocolate", 20.50);
	        items.put("Water", 15.00);

	        balance = 0.0;
	    }
	 public void show_items() {
	        System.out.println("Available Items:");
	        for (String item : items.keySet()) {
	            System.out.println(item + " - $" + items.get(item));
	        }
	    }
	 public void insert_money(double amount) {
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Inserted: $" + amount);
	            System.out.println("Current Balance: $" + balance);
	        } else {
	            System.out.println("Invalid amount.");
	        }
	    }
	 public void buy(String item_name) {
	        if (!items.containsKey(item_name)) {
	            System.out.println("Item not found!");
	            return;
	        }

	        double price = items.get(item_name);

	        if (balance >= price) {
	            balance = balance - price;
	            System.out.println("Purchased: " + item_name + " for $" + price);
	            System.out.println("Remaining Balance: $" + balance);
	        } else {
	            System.out.println("Insufficient balance to buy " + item_name);
	        }
	    }
	 public void return_change() {
	        System.out.println("Returning change: $" + balance);
	        balance = 0;
	    }
}



public class Main {
	
	public static void main(String[] args) {
		
		VendingMachine vm = new VendingMachine();
		vm.show_items();
		vm.insert_money(50.00);
		vm.buy("Water");
		vm.buy("Chocolate");
		vm.buy("Coke");
		vm.return_change();
	}

}
