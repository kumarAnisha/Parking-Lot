package DecoratorDesign;

public class CheeseTopping extends PizzaTopping{
    public CheeseTopping(BasePizza basePizza){
        super(basePizza);
    }
    @Override
    public int calculatePrice(){
        return basePizza.calculatePrice() + 50;
    }
    @Override
    public void addDescription(){
        basePizza.addDescription();
        System.out.println("Added Cheese Topping");
    }
    
}
