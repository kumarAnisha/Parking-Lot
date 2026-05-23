package DecoratorDesign;
    
public class VegDelightPizza implements BasePizza{

    @Override
    public int calculatePrice() {
        // TODO Auto-generated method stub
       return 200;
    }
    @Override
    public void addDescription() {
       
        System.out.println("This is a Veg Delight Pizza");
    }
    
}
