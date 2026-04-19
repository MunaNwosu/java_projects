
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import javax.sound.midi.Receiver;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("File to read: ");
        String fileName = scanner.nextLine();
        ArrayList<Recipe> recipes = readRecipeFromFile(fileName);
        
        System.out.println("\nCommands: list - lists the recipes\n" +
                        "stop - stops the program\n" +
                        "find name - searches recipes by name\n" + 
                        "find cooking time - searches recipes by cooking time\n" +
                        "find ingredient - searches recipes by ingredient");

        

        while (true) {
            System.out.print("\nEnter command: ");
            String command = scanner.nextLine();

            if(command.equals("list")){
                for(Recipe recipe:recipes){
                    recipe.printlist();
                }
            }else if(command.equals("find name")){
                System.out.print("Searched word: ");
                String findname = scanner.nextLine();
                System.out.println("\nRecipes: ");
                for(Recipe recipe:recipes){
                    recipe.findRecipeByName(findname);
                }
            }else if(command.equals("find cooking time")){
                System.out.print("Max cooking time: ");
                int cookingTime = Integer.valueOf(scanner.nextLine());
                System.out.println("\nRecipes: ");
                for(Recipe recipe:recipes){
                    recipe.findRecipeByTime(cookingTime);
                }
            }else if(command.equals("find ingredient")){
                System.out.print("Ingredient: ");
                String ingredient = scanner.nextLine();
                for(Recipe recipe:recipes){
                    recipe.findRecipeByIngredient(ingredient);
                }
            }else if(command.equals("stop")){
                break;
            }     
        }
    }

    public static ArrayList<Recipe> readRecipeFromFile(String file){
        ArrayList<Recipe> recipes = new ArrayList<>();
        ArrayList<String> ingredients = new ArrayList<>();
        
        
        try(Scanner fileReader = new Scanner(Paths.get(file))){
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
             
                if (line.isEmpty()) {
                    if(!ingredients.isEmpty()){
                    String name = ingredients.get(0);
                    int time = Integer.valueOf(ingredients.get(1));
                    ingredients.remove(0);
                    ingredients.remove(0);                    
                    recipes.add(new Recipe(name, time, ingredients));
                        
                    ingredients.clear();  
                    }
                    continue;
                }

                if(!line.isBlank()){
                    ingredients.add(line);
                }

            }
        } catch (Exception e){
            System.out.println("Could not read the specified file.");
        }

        //Last Recipe
        if (!ingredients.isEmpty()) {
            String name = ingredients.get(0);
            int time = Integer.valueOf(ingredients.get(1));
            ingredients.remove(0);
            ingredients.remove(0);
            recipes.add(new Recipe(name, time, ingredients));
        }
        return recipes;
    }
}
