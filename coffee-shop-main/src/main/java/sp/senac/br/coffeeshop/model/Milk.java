package main.java.sp.senac.br.coffeeshop.model;

public class Milk extends CaffeeDecorator {

    public Milk(Coffee coffe) {
        super(coffe);
    }

    @Override
    public String getName() {
        return coffe.getName() + " com Milk";
    }

    @Override
    public String getImageUrl() {
        return coffe.getImageUrl() + "-milk";
    }

    @Override
    public String getDescription() {
        return coffe.getDescription() + " Acrescentando leite leite";
    }

}
