public class DeluxePizza extends Pizza{
    public DeluxePizza(boolean veg){
        super(veg);
        super.addExtraChesse();
        super.addExtraToppings();
    }
}
