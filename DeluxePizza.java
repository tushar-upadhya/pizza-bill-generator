public class DeluxePizza extends Pizza {

    public DeluxePizza(boolean veg) {
        super(veg);
        // Deluxe comes with cheese + toppings by default
        super.addExtraCheese();
        super.addExtraToppings();
    }
}
