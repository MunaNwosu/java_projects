import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Recipe {
    private String name;
    private int time;
    private ArrayList<String> ingredients;

    public Recipe(String name, int time, ArrayList<String> ingredients){
        this.ingredients =  new ArrayList<>(ingredients);
        this.name = name;
        this.time = time;
    }

    public String name(){
        return this.name;
    }
    public Integer time() {
        return this.time;
    }

    public void printlist(){
        System.out.println(name + ", cooking time: " + time);
    }

    public void findRecipeByName(String findRecipe){
        if(this.name.contains(findRecipe)){
            printlist();
        }
    }

    public void findRecipeByTime(int time){
        if(this.time<=time){
            printlist();
        }
    }

    public void findRecipeByIngredient(String findIngredient){
        for(String ingredient:ingredients){
            if(ingredient.equals(findIngredient)){
                printlist();
            }
        }
    }


    public String toString(){
        return "name: " + this.name + " time: " + this.time;
    }
}
