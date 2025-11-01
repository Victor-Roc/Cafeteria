package sp.senac.br.coffeeshop.service;

import org.springframework.stereotype.Service;
import sp.senac.br.coffeeshop.model.Chantilly;
import sp.senac.br.coffeeshop.model.Coffee;
import sp.senac.br.coffeeshop.model.Milk;
import sp.senac.br.coffeeshop.model.SimpleCoffee;

import java.util.HashSet;
import java.util.Set;

@Service
public class OrderService {
    private final Set<Coffee> orderItems = new HashSet<>();

    public void addProductToOrder(Coffee product) {
        orderItems.add(product);
    }

    public void removeProductFromOrder(Coffee product) {
        orderItems.remove(product);
    }

    public Coffee getOrder() {

        // 1. se a lista de pedidos estiver vazia, retornar um placeholder
        if (orderItems.isEmpty()) {
            return getEmptyOrderPlaceholder();
        }

        // 2. Instanciar o café base
        Coffee coffee = new SimpleCoffee();

        // 3. Aplicar cada decorador sobre o café
        for (Coffee item : orderItems) {
            if (item instanceof Milk) {
                coffee = new Milk(coffee);
            } else if (item instanceof Chantilly) {
                coffee = new Chantilly(coffee);
            
            }
        }
        return coffee;
    }

    private Coffee getEmptyOrderPlaceholder() {
        return new Coffee() {
            @Override
            public String getName() {
                return "nenhum produto adicionado";
            }

            @Override
            public String getImageUrl() {
                return "placeholder";
            }

            @Override
            public String getDescription() {
                return "adicione produtos ao pedido";
            }

            @Override
            public double getPrice() {
                return 0;
            }
        };
    }

}
