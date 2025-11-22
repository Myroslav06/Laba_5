import java.util.List;

// 3317 % 13 = 2

/**
 * Main class to demonstrate the functionality of the Electrical Appliance Hierarchy.
 * Variant 2.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Starting Laboratory Work #5 (Variant 2) ---\n");

        Apartment myApartment = new Apartment();

        try {
            // 1. Create objects (Hierarchy usage)
            // Using try-catch blocks inside to demonstrate robust object creation handling
            try {
                myApartment.addAppliance(new KitchenAppliance("Samsung Fridge", 150.0, 2.5));
                myApartment.addAppliance(new KitchenAppliance("Microwave", 1200.0, 15.0)); // High EMR
                myApartment.addAppliance(new EntertainmentAppliance("Sony TV", 200.0, 5.0));
                myApartment.addAppliance(new EntertainmentAppliance("Gaming PC", 600.0, 8.5));
                myApartment.addAppliance(new CleaningAppliance("Robot Vacuum", 40.0, 1.2));
                
                // Intentional Error for demonstration: Negative power
                // myApartment.addAppliance(new KitchenAppliance("Broken Toaster", -50.0, 1.0)); 
                
            } catch (InvalidApplianceParamException e) {
                System.err.println("Error creating appliance: " + e.getMessage());
            }

            System.out.println("--- Initial List of Appliances ---");
            myApartment.printAppliances();

            // 2. Plug some appliances into the socket
            System.out.println("\n--- Plugging in devices ---");
            // Assuming index 0 is Fridge, 2 is TV, 4 is Vacuum
            myApartment.getAppliances().get(0).plugIn(); 
            myApartment.getAppliances().get(2).plugIn();
            myApartment.getAppliances().get(4).plugIn();

            // 3. Calculate total power consumption
            double totalLoad = myApartment.calculateTotalPowerConsumption();
            System.out.println("Total Power Consumption (Active): " + totalLoad + " Watts");

            // 4. Sort appliances by power consumption
            System.out.println("\n--- Sorting Appliances by Power Consumption ---");
            myApartment.sortByPower();
            myApartment.printAppliances();

            // 5. Find appliances by EMR range
            System.out.println("\n--- Finding Appliances with EMR between 4.0 and 10.0 ---");
            try {
                List<ElectricalAppliance> found = myApartment.findByEmissionRange(4.0, 10.0);
                if (found.isEmpty()) {
                    System.out.println("No devices found in this range.");
                } else {
                    found.forEach(System.out::println);
                }
                
                // Test invalid range exception
                // myApartment.findByEmissionRange(10.0, 5.0);

            } catch (InvalidApplianceParamException e) {
                System.err.println("Search Error: " + e.getMessage());
            }

        } catch (Exception e) {
            // Global exception handler for unexpected runtime errors
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}