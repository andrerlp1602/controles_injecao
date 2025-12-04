package dev.paglione.desafio.controle.injecao.entities;

public class Order {

    private Integer order;
    private Double basic;
    private Double discount;

    public Order(Integer order, Double basic, Double discount) {
        this.order = order;
        this.basic = basic;
        this.discount = discount;
    }

    public Integer getOrder() {
        return order;
    }

    public Double getBasic() {
        return basic;
    }

    public Double getDiscount() {
        return discount;
    }
}
