import java.util.ArrayList;

public class BoxWithMaxWeight extends Box {

    private ArrayList<Item> items;
    private int maxWeight;

    public BoxWithMaxWeight(int capacity){
        this.maxWeight = capacity;
        this.items = new ArrayList<>();
    }

    public void add(Item item){
       int currWeight = 0;
       for(Item currItem:items){
        currWeight+= currItem.getWeight();
       }
       if(item.getWeight() + currWeight <= this.maxWeight){
            items.add(item);
       }
    }

    public boolean isInBox(Item checkItem){
        if(items.contains(checkItem)){
            return true;
        } else{
            return false;
        }
    }
}
