import java.util.ArrayList;

public class Box implements Packable{

    private double maxCapacity; //kg
    private ArrayList<Packable> packableitems;

    public Box(double maxCapacity){
        this.maxCapacity = maxCapacity;
        this.packableitems = new ArrayList<>();
    }

    public void add(Packable packable){
        if(packable.weight() + weight() <= this.maxCapacity){
            packableitems.add(packable);
        }
    }

    public double weight(){
        double totalWeight = 0;
            for(Packable item:packableitems){
                totalWeight += item.weight();
            }
            return totalWeight;
        }
    
    public String toString(){
        return "Box: " + packableitems.size() + " items, total weight " +  weight() + " kg";
    }


}
