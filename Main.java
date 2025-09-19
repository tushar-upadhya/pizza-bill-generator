import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🍕 Welcome to Pizza Shop!");
        System.out.print("Choose Pizza Type (1 = Normal, 2 = Deluxe): ");
        int pizzaType = sc.nextInt();

        System.out.print("Is it Veg? (true/false): ");
        boolean isVeg = sc.nextBoolean();

        Pizza pizza;

        if (pizzaType == 2) {
            pizza = new DeluxePizza(isVeg);
            System.out.println("👉 Deluxe Pizza selected!");
        } else {
            pizza = new Pizza(isVeg);
            System.out.println("👉 Normal Pizza selected!");

            System.out.print("Add Extra Cheese? (true/false): ");
            if (sc.nextBoolean()) {
                pizza.addExtraCheese();
            }

            System.out.print("Add Extra Toppings? (true/false): ");
            if (sc.nextBoolean()) {
                pizza.addExtraToppings();
            }
        }

        System.out.print("Opt for Take Away? (true/false): ");
        if (sc.nextBoolean()) {
            pizza.takeAWay();
        }

        System.out.println("\n📃 Your Final Bill:");
        pizza.getBill();

        sc.close();
    }
}
