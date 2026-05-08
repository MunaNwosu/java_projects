import java.util.ArrayList;

public class OneItemBox extends Box{

    private int capacity;
    private ArrayList<Item> items;


    public OneItemBox(){
        this.capacity = 1;
        this.items = new ArrayList<>();
    }

    public void add(Item item){
        if(this.items.isEmpty()){
            items.add(item);
        }
    }

    public boolean isInBox(Item item){
        if(items.contains(item)){
            return true;
        } else{
            return false;
        }
    }

}
