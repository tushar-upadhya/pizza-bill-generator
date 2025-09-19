public class Pizza {

    private int price;
    private boolean veg;
    private final int addExtraCheesePrice = 100;
    private final int addExtraToppingsPrice = 150;
    private final int backPack = 20;
    private int basePizzaPrice;

    private boolean isExtraCheeseAdded = false;
    private boolean isExtraToppingsAdded = false;
    private boolean isOptedForTakeAWay = false;

    public Pizza(boolean veg) {
        this.veg = veg;
        if (this.veg) {
            this.price = 300;
        } else {
            this.price = 400;
        }
        basePizzaPrice = this.price;
    }

    public void addExtraCheese() {
        if (!isExtraCheeseAdded) {
            isExtraCheeseAdded = true;
            this.price += addExtraCheesePrice;
        }
    }

    public void addExtraToppings() {
        if (!isExtraToppingsAdded) {
            isExtraToppingsAdded = true;
            this.price += addExtraToppingsPrice;
        }
    }

    public void takeAWay() {
        if (!isOptedForTakeAWay) {
            isOptedForTakeAWay = true;
            this.price += backPack;
        }
    }

    public void getBill() {
        StringBuilder bill = new StringBuilder();
        bill.append("Base Pizza Price: ").append(basePizzaPrice).append("\n");

        if (isExtraCheeseAdded) {
            bill.append("Extra Cheese Added: ").append(addExtraCheesePrice).append("\n");
        }
        if (isExtraToppingsAdded) {
            bill.append("Extra Toppings Added: ").append(addExtraToppingsPrice).append("\n");
        }
        if (isOptedForTakeAWay) {
            bill.append("Take Away Added: ").append(backPack).append("\n");
        }

        bill.append("Total Bill: ").append(this.price).append("\n");
        System.out.println(bill);
    }
}
