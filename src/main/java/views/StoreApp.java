package views;

import java.util.Scanner;
import controller.StoreController;

public class StoreApp {

	public static void main (String[] args) {

	// Creating instance of controller to hold data
	boolean running = true;
	StoreController controller = new StoreController();
	Scanner sc = new Scanner(System.in);
	System.out.println("Welcome to Smartphone Inventory Management System");
	
	
	// System loop for continuity:
	while (running) {
		// Operation Choice:
		System.out.println("Select operation (1-4):");
		System.out.println("1. Add Product\t 2. Delete Product\n 3. Edit Product\t 4. Exit");
		int option = sc.nextInt();
		
		switch(option) {
		
			case 1 -> {
				System.out.println("Adding product...");
				controller.addNewProduct();
				}
			
			case 2 -> {
				System.out.println("Deleting product...");
				controller.deleteProduct();
				}
			
			case 3 -> {
				System.out.println("Editing product...");
				controller.updateProduct();
				}
			
			case 4 -> {
				System.out.println("Exiting...\n Have a nice day!");
				running = false;
				}
			
			default -> {
				System.out.println("Invalid selection.");
				sc.nextLine();
				}
			}
		}
		sc.close();
	}
}