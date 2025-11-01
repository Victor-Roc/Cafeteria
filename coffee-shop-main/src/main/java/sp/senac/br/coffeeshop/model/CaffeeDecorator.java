package sp.senac.br.coffeeshop.model;

public abstract class CaffeeDecorator implements Coffee {

    protected Coffee coffe;

    public CaffeeDecorator(Coffee coffe) {
        this.coffe = coffe;
    }

    @Override
    public double getPrice() {
        return coffe.getPrice();
    }

    @Override
    public String getName(){
        return coffe.getName();
    }

    @Override
    public String getImageUrl() {
        return coffe.getImageUrl();
    }

    @Override
    public String getDescription() {
        return coffe.getDescription();
    }
}
