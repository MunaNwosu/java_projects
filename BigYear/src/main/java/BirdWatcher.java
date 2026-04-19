import java.util.ArrayList;
import java.util.Scanner;

public class BirdWatcher {

    private Scanner scan;
    private ArrayList<Observations> observations;

    public BirdWatcher(Scanner scanner){
        this.scan = scanner;
        this.observations = new ArrayList<>();
        
    }

    public void start(){
        while(true){
            System.out.print("? ");
            String command = scan.nextLine();
            
            if(command.equals("Quit")){
                break;
            }else if(command.equals("Add")){
                addBird();
                
            }else if(command.equals("Observation")){
                observationsTracker();   
            }else if(command.equals("All")){
                printAllBirds();
            }else if(command.equals("One")){
                System.out.print("Bird? ");
                String birdName = scan.nextLine();
                printbird(birdName);
            }
        }
        System.out.println(observations);
    }

    public void addBird(){
        System.out.print("Name: ");
        String name = scan.nextLine();
        System.out.print("Name in Latin: ");
        String latinName = scan.nextLine();
        observations.add(new Observations(name,latinName));
    }

    public void observationsTracker(){
        Boolean foundBird = false;
        System.out.print("Bird? ");
        String birdName = scan.nextLine();
        for(Observations observations:observations){
            if(observations.findbird(birdName)){
                observations.increaseObservation(); 
                foundBird = true;
                break;
            }
        }
        if(!foundBird){
            System.out.println("Not a bird! ?");
        }
    }

    public void printAllBirds(){
        for(Observations observations:observations){
            System.out.print(observations.getName() + "( " + observations.getLatinName() + "): " + observations.getOberservationCount());
        }
    }

    public void printbird(String birdName){
        for(Observations observations:observations){
            if(observations.findbird(birdName)){
                System.out.print(observations.getName() + "( " + observations.getLatinName() + "): " + observations.getOberservationCount() + "Observations ");
                break;
            }
        }
    }
}
