package controller;
import java.util.Scanner;
import java.util.ArrayList;
import model.SmartphoneModel;

public class StoreController {
	
	private ArrayList<SmartphoneModel> smartphoneModels = new ArrayList<>();
	
	public void addNewProduct() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the model code: ");
		String modelCode = sc.nextLine();
		
		System.out.println("Enter the model name: ");
		String modelName = sc.nextLine();
		
		System.out.println("Enter the model company: ");
		String modelCompany = sc.nextLine();
		
		System.out.println("Enter the model release date: ");
		String modelReleaseDate = sc.nextLine();
		
		System.out.println("Enter the model version: ");
		String modelVersion = sc.nextLine();
		
		System.out.println("Enter the model quantity: ");
		int modelQuantity = sc.nextInt();
		
		System.out.println("Enter the model price: ");
		float modelPrice = sc.nextFloat();
		
		sc.close();
		
		SmartphoneModel newPhone = new SmartphoneModel(modelCode, modelName, modelCompany, modelReleaseDate, modelVersion, modelQuantity, modelPrice);
		smartphoneModels.add(newPhone);
	}
	
	public void deleteProduct() { // Removed parameter as you gather it inside
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter code to delete: ");
		String modelCode = sc.nextLine();
		boolean found = false;
		
		for (int i=0; i < smartphoneModels.size(); i++) {
			if (smartphoneModels.get(i).getModelCode().equals(modelCode)) {
				smartphoneModels.remove(i);
				System.out.println("The product of code: "+ modelCode + " has been deleted.");
				found = true;
				break;
			}
		}
		if (!found) System.out.println("Product not found");
		
		sc.close();
	}
	
	public void updateProduct() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the model code of product to update: ");
		String modelCode = sc.nextLine();
		
		SmartphoneModel editPhone = null;
		for (SmartphoneModel phone : smartphoneModels) {
			if (phone.getModelCode().equals(modelCode)) {
				editPhone = phone;
				break;
			}
		}
		if (editPhone == null) {
			System.out.println("Product not found.");
			sc.close();
			return;
		}
		
		System.out.println("What field to edit?\n1. Name\n2. Price\n3. Quantity\n4. Company\n5. Version");
		int choice = sc.nextInt();
		sc.nextLine();
		
		switch (choice) {
			case 1 -> {
				System.out.println("Enter new name: ");
				editPhone.setModelName(sc.nextLine());
			}
			case 2 -> {
				System.out.println("Enter new price: ");
				editPhone.setModelPrice(sc.nextFloat());
			}
			case 3 -> {
				System.out.println("Enter new quantity: ");
				editPhone.setModelQuantity(sc.nextInt());
			}
			case 4 -> {
				System.out.println("Enter new company: ");
				editPhone.setModelCompany(sc.nextLine()); // Fixed: was setModeCompany
			}
			case 5 -> {
				System.out.println("Enter new version: ");
				editPhone.setModelVersion(sc.nextLine());
			}
			default -> System.out.println("Invalid choice.");
		}
		System.out.println("Update complete");
		sc.close();
	}
}