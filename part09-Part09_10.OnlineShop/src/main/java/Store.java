import java.util.Scanner;

public class Store {

    private Warehouse warehouse;
    private Scanner scanner;

    public Store(Warehouse warehouse, Scanner scanner) {
        this.warehouse = warehouse;
        this.scanner = scanner;
    }

    public void shop(String customer) {
        ShoppingCart cart = new ShoppingCart();
        System.out.println("Welcome to the store " + customer);
        System.out.println("our selection:");

        for (String product : this.warehouse.products()) {
            System.out.println(product);
        }

        while (true) {
            System.out.print("What to put in the cart (press enter to go to the register): ");
            String product = scanner.nextLine();
            if (product.isEmpty()) {
                break;
            }
            if(product.equals("bread")){
                if(this.warehouse.take(product)== true);
                    cart.add(product,7);
            } else if(product.equals("coffee")){
                if(this.warehouse.take(product)== true);
                    cart.add(product,5);
            } else if(product.equals("milk")){
                if(this.warehouse.take(product)== true);
                    cart.add(product,3);
            } else if(product.equals("cream")){
                if(this.warehouse.take(product)== true);
                    cart.add(product,2);
            }
        }

        System.out.println("your shoppingcart contents:");
        cart.print();
        System.out.println("total: " + cart.price());
    } 

}
