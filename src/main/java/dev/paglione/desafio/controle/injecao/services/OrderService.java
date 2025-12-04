package dev.paglione.desafio.controle.injecao.services;

import dev.paglione.desafio.controle.injecao.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order){
        double percentageDiscount = order.getDiscount() / 100;
        return order.getBasic() - (order.getBasic() * percentageDiscount) + shippingService.shipment(order);
    }

}
