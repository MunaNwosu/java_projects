
import java.util.ArrayList;
import java.util.Scanner;

public class mainProgram {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("\nMenu: \nAdd- adds a bird\n" +
                            "Observation- adds an observation\n" +
                            "All- prints all birds\n"+
                            "One- prints one bird\n"+
                            "Quit- ends the program\n");
        
        BirdWatcher birdWatcherInterface = new BirdWatcher(scan);
        birdWatcherInterface.start();
    }

}
