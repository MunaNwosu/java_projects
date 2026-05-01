

public class Main {

    public static void main(String[] args) {

    
        ProductWarehouseWithHistory juice = new ProductWarehouseWithHistory("Juice", 1000.0, 1000.0);
        ProductWarehouseWithHistory food = new ProductWarehouseWithHistory("Food", 20000.0, 900.0);

        juice.takeFromWarehouse(11.3);
        juice.addToWarehouse(1.0);

        food.takeFromWarehouse(150.0);
        food.takeFromWarehouse(223.5);
        food.addToWarehouse(20.0);

        juice.printAnalysis();
        System.out.println("\n");
        food.printAnalysis();
    }

}
