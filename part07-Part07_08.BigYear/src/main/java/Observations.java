
public class Observations {

    private String name;
    private String latinName;
    private int observationCount;

    public Observations(String name, String latinName){
        this.name = name;
        this.latinName = latinName;
        this.observationCount = 0;
    }

    public Boolean findbird(String name){
        if(this.name.equals(name)){
            return true;
        }
        return false;
    }
    
    public String getName(){
        return this.name;
    }

    public String getLatinName(){
        return this.latinName;
    }

    public int getOberservationCount(){
        return this.observationCount;
    }

    public void increaseObservation(){
        this.observationCount++;
    }

    public String toString(){
        return "Name:" + this.name + " latin name: "+ this.latinName +" Observations: " + this.observationCount;
    }

}
