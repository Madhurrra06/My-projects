import java.util.Scanner;

public class PetrolPumpSimple  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    
        String[] fuelTypes = {"Petrol", "Diesel", "Premium Petrol"};
        double[] prices = {105.50, 92.30, 115.75};
        System.out.println("----- Bhartiya Petrol Pump -----");
        System.out.println("Fuel Types Available:");
        for (int i = 0; i < fuelTypes.length; i++) {
            System.out.println((i + 1) + ". " + fuelTypes[i] + " - Rs. " + prices[i] + " per litre");
        }
        System.out.print("\nEnter your choice (1-3): ");
        int choice = sc.nextInt();
        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice!");
            return; 
        }
        System.out.print("Enter quantity in litres: ");
        double litres = sc.nextDouble();
        double price = prices[choice - 1]; 
        double total = price * litres;
        System.out.println("\n.....BILL .....");
        System.out.println("Fuel Type  : " + fuelTypes[choice - 1]);
        System.out.println("Price/Ltr  : Rs. " + price);
        System.out.println("Quantity   : " + litres + " L");
        System.out.println("------------------------");
        System.out.println("Total Bill : Rs. " + total);
        sc.close();
    }
}
