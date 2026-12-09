import java.util.ArrayList;

public abstract class Recipe {

    public static int recipeCount = 0;

    protected String dishName;

    protected ArrayList<Ingredient> ingredients;

    public Recipe(String dishName) {

        this.dishName = dishName;

        this.ingredients = new ArrayList<>();

        recipeCount++;
    }

    public String getDishName() {
        return dishName;
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public abstract String getInfo();
}