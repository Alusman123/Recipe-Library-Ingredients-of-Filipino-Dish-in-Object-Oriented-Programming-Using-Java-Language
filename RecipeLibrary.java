import java.util.ArrayList;

public class RecipeLibrary implements Manageable {

    private ArrayList<Recipe> recipes;

    public RecipeLibrary() {

        recipes = new ArrayList<>();
    }

    @Override
    public void addRecipe(Recipe recipe) {

        recipes.add(recipe);
    }

    public String getRecipesText() {

        String result = "";

        result += "TOTAL RECIPES: " + recipes.size() + "\n";

        if (recipes.isEmpty()) {

            result += "\nNo recipes available.\n";

        } else {

            for (Recipe recipe : recipes) {

                result += recipe.getInfo();
            }
        }

        return result;
    }
}