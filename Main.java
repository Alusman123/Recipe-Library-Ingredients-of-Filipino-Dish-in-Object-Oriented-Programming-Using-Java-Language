import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static RecipeLibrary library = new RecipeLibrary();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("    RECIPE LIBRARY OF FILIPINO DISHES");
            System.out.println("========================================");
            System.out.println("              MAIN MENU");
            System.out.println("----------------------------------------");
            System.out.println("[1] ADD RECIPE");
            System.out.println("[2] VIEW RECIPES");
            System.out.println("[3] CLEAR SCREEN");
            System.out.println("[4] EXIT");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    addRecipe();
                    break;

                case "2":
                    viewRecipes();
                    break;

                case "3":
                    clearScreen();
                    break;

                case "4":
                    System.out.println();
                    System.out.println("========================================");
                    System.out.println("   THANK YOU FOR USING RECIPE LIBRARY!");
                    System.out.println("========================================");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
                    break;
            }
        }

        input.close();
    }

    
    public static void addRecipe() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("              ADD RECIPE");
        System.out.println("========================================");

        System.out.print("Enter Dish Name: ");
        String dishName = input.nextLine().trim();

        System.out.print("Enter Ingredient: ");
        String ingredientName = input.nextLine().trim();

        if (dishName.isEmpty() || ingredientName.isEmpty()) {
            System.out.println("Please fill in all fields!");
            return;
        }

        Recipe recipe = new FilipinoDish(dishName);

        Ingredient ingredient =
                new Ingredient(ingredientName, "1 Serving");

        recipe.addIngredient(ingredient);

        library.addRecipe(recipe);

        System.out.println();
        System.out.println("Recipe Added Successfully!");
    }

   
    public static void viewRecipes() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             RECIPE RECORDS");
        System.out.println("========================================");

        System.out.println(library.getRecipesText());
    }

    public static void clearScreen() {

        for (int i = 0; i < 40; i++) {
            System.out.println();
        }

        System.out.println("Screen Cleared Successfully!");
    }
}