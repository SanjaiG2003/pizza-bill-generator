public class Main{
    public static void main(String[] args) {
        Pizza basepizza = new Pizza(false);
        basepizza.addExtraChesse();
        basepizza.addExtraToppings();
        basepizza.TakeAway();
        basepizza.GetBill();

//        DeluxePizza dp = new DeluxePizza(true);
//        dp.GetBill();
    }
}