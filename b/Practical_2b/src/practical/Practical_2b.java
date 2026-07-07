package practical;

// 1. Defining the Interface
interface PremiumBike {
    void displaySpecifications();
    void testTopSpeed();
}

// 2. Implementing the interface for the Triumph Speed 400
class TriumphSpeed400 implements PremiumBike {
    private String modelName = "Triumph Speed 400";
    private String engine = "349cc Liquid-Cooled Single"; 
    private double power = 37.0; 
    private int topSpeed = 147; 

    @Override
    public void displaySpecifications() {
        System.out.println("--- " + modelName + " ---");
        System.out.println("Engine: " + engine);
        System.out.println("Power Output: " + power + " PS");
    }

    @Override
    public void testTopSpeed() {
        System.out.println(modelName + " cleanly accelerates up to a electronically limited top speed of " + topSpeed + " km/h.");
    }
}

// 3. Implementing the interface for the KTM 390 Duke
class Ktm390Duke implements PremiumBike {
    private String modelName = "KTM 390 Duke (Gen-3)";
    private String engine = "349.32cc Liquid-Cooled LC4c Single";
    private double power = 41.5; 
    private int topSpeed = 167; 

    @Override
    public void displaySpecifications() {
        System.out.println("--- " + modelName + " ---");
        System.out.println("Engine: " + engine);
        System.out.println("Power Output: " + power + " PS");
    }

    @Override
    public void testTopSpeed() {
        System.out.println(modelName + " aggressively rockets forward to reach a blistering top speed of " + topSpeed + " km/h.");
    }
}

// Main class to execute the program
public class Practical_2b {
    public static void main(String[] args) {
        PremiumBike triumph = new TriumphSpeed400();
        PremiumBike ktm = new Ktm390Duke();

        triumph.displaySpecifications();
        triumph.testTopSpeed();

        System.out.println("\n========================================\n");

        ktm.displaySpecifications();
        ktm.testTopSpeed();
    }
}