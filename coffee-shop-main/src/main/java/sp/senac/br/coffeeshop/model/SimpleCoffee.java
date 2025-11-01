package sp.senac.br.coffeeshop.model;

public class SimpleCoffee implements Coffe {
    
    @Override
    public double getPrice() {
        return 9.99;
    }

    @Override
    public String getName() {
        return "Café Simples";
    }

    @Override
    public String getImageUrl() {
        return "coffe";
    }

    @Override
    public String getDescription() {
        return "Delicioso café expresso.";
    }
}
