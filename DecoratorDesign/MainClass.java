package DecoratorDesign;

public class MainClass {
    public static void main(String[] args) {
       BasePizza VegDelightWithMushRoom = new MushroomTopping(new VegDelightPizza());
        VegDelightWithMushRoom.addDescription();
         int price = VegDelightWithMushRoom.calculatePrice();
         
         System.out.println("Total Price: " + price);
    
    BasePizza MargheritaWithCheeseAndMushRoom = new CheeseTopping(new MushroomTopping(new MargaritaPizza()));
    MargheritaWithCheeseAndMushRoom.addDescription();
    int price1 = MargheritaWithCheeseAndMushRoom.calculatePrice();
    System.out.println("Total Price: " + price1);
    }
}
