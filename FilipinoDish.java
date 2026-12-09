public class FilipinoDish extends Recipe {

    public FilipinoDish(String dishName) {
        super(dishName);
    }

    @Override
    public String getInfo() {

        String info = "\n========================================\n";

        info += "          FILIPINO DISH RECIPE\n";
        info += "========================================\n";

        info += "Dish Name: " + dishName + "\n";
        info += "----------------------------------------\n";

        info += "Ingredients:\n";

        for (Ingredient ingredient : ingredients) {

            info += "- " + ingredient.toString() + "\n";
        }

        info += "========================================\n";

        return info;
    }
}