package DecoratorDesign;

public class MushroomTopping extends PizzaTopping{
    public MushroomTopping(BasePizza basePizza){
        super(basePizza);
    }
    @Override
    public int calculatePrice(){
        return basePizza.calculatePrice() + 30;
    }
    @Override
    public void addDescription(){
        basePizza.addDescription();
        System.out.println("Added Mushroom Topping");
    }
    
}
