package main.java.sp.senac.br.coffeeshop.model;

public class Chantilly extends CaffeeDecorator {

    public Chantilly(Coffee coffe) {
        super(coffe);
    }

    @Override
    public String getName() {
        return coffe.getName() + " com Chantilly";
    }

    @Override
    public String getImageUrl() {
        return coffe.getImageUrl() + "-chantilly";
    }

    @Override
    public String getDescription() {
        return coffe.getDescription() + " Acrescentando chantilly por cima";
    }

}
