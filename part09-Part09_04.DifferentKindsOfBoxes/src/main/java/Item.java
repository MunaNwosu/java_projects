import java.util.Objects;

public class Item {

    private String name;
    private int weight;

    public Item(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public Item(String name) {
        this(name, 0);
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public boolean equals(Object comparedObject){
        if(this == comparedObject){
            return true;
        }

        if(!(comparedObject instanceof Item)){
            return false;
        }

        Item newObject = (Item) comparedObject;

        if(this.name.equals(newObject.name)){
            return true;
        }

        return false;
    }

    public int  hashCode(){
        if(this.name == null){
            return this.weight;
        }

        return Objects.hash(this.name);
    }

}
