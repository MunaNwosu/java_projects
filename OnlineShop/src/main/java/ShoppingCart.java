import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private Map<String, Item> cart;

    public ShoppingCart(){
        this.cart = new HashMap<>();

    }
    public void add(String product, int price){
        
        if(!cart.containsKey(product)){
            Item item = new Item(product, 1, price);
            this.cart.put(product, item);
        } else{

            this.cart.get(product).increaseQuantity();
        }
        
    }

    public int price(){
        int total = 0;

        for(String item:cart.keySet()){
            total += cart.get(item).price();
        }

        return total;
    }

    public void print(){
        for(String item:cart.keySet()){
            System.out.println(cart.get(item));
        }
    }
}
