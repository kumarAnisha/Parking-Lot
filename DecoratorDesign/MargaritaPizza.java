package DecoratorDesign;

public class MargaritaPizza implements BasePizza{

    @Override
    public int calculatePrice() {
        // TODO Auto-generated method stub
       return 150;
    }
    @Deprecated
    public void addDescription() {
        // TODO Auto-generated method stub
        System.out.println("This is a Margarita Pizza");
    }
    
}
