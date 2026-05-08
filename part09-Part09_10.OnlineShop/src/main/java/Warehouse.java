import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Warehouse {

    private Map<String, Integer> productPrice;
    private Map<String, Integer> productStock;

    public Warehouse(){
        this.productPrice = new HashMap<>();
        this.productStock = new HashMap<>();
    }

    public void addProduct(String product, int price, int stock){
        this.productPrice.put(product, price);
        this.productStock.put(product, stock);
    }

    public int price(String product){
        for(String currProduct:productPrice.keySet())
            if(currProduct.equals(product)){
                return this.productPrice.get(product);
            }
        return -99;
    }

    public int stock(String product){
        for(String currProduct:productStock.keySet()){
            if(currProduct.equals(product)){
                return this.productStock.get(product);
            }
        }
        return 0;
    }

    public boolean take(String product){

        int newValue = 0;

        for(String currProduct:productStock.keySet()){
            if(currProduct.equals(product)){
                if(productStock.get(currProduct) > 1){
                    newValue = productStock.get(currProduct) - 1;
                    this.productStock.put(product, newValue);
                    return true;
                }else if(productStock.get(currProduct) == 1){
                    this.productStock.put(product, newValue);
                    return true;
                }else{
                    return false;
                }
            }
        }
        return false;
    }

    public Set<String> products(){
        Set<String> products = new HashSet<>();

        for(String product:productPrice.keySet()){
            products.add(product);
        }
        return products;
    }
}