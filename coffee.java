import java.util.ArrayList;

public class coffee {
    private String customerName;
    private int numberOfCups;
    private double pricePerCup;

    
    public coffee(String customerName, int numberOfCups, double pricePerCup) {
        this.customerName = customerName;
        this.pricePerCup = pricePerCup;

        setNumberOfCups(numberOfCups);
    }

    
    public void setNumberOfCups(int numberOfCups) {
        if (numberOfCups >= 1 && numberOfCups <= 50) {
            this.numberOfCups = numberOfCups;
        } else {
            System.out.println("Invalid order size.");
            this.numberOfCups = 0; // Defaulting to 0 if invalid
        }
    }

    // Method to calculate total with 10% discount for > 10 cups
    public double calculateTotal() {
        double total = numberOfCups * pricePerCup;
        if (numberOfCups > 10) {
            total = total * 0.90; 
        }
        return total;
    }

    public void displayOrder() {
        System.out.println("Customer: " + customerName + 
      " | Cups: " + numberOfCups + 
  " | Total: $" + String.format("%.2f", calculateTotal()));
    }

    public static void main(String[] args) {
        ArrayList<coffee> orders = new ArrayList<>();

        orders.add(new coffee("B", 5, 2.50));
        orders.add(new coffee("R", 12, 3.00));
        orders.add(new coffee("Na", 60, 2.00));

        for (coffee order : orders) {
            order.displayOrder();
        }
    }
}
