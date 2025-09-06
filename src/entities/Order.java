package entities;

import entities.enums.OrderStatus;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;

public class Order {
    private Date moment;
    private OrderStatus status;
    private Client client;
    private List<OrderItem> items = new ArrayList<>();

    public Order() {}

    public Order(Date moment, OrderStatus status, Client client) {
        this.moment = moment;
        this.status = status;
        this.client = client;
    }

    public Date getMoment() {
        return moment;
    }
    public void setMoment(Date moment) {
        this.moment = moment;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
    public Client getClient() {
        return client;
    }
    public void setClient(Client client) {
        this.client = client;
    }
    public List<OrderItem> getItems() {
        return items;
    }
    public void addItem(OrderItem item) {
        items.add(item);
    }
    public void removeItem(OrderItem item) {
        items.remove(item);
    }
    public double total() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.subTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("ORDER SUMMARY: ").append("\n");
        builder.append("Order moment: ");
        builder.append(moment).append("\n");
        builder.append("Order Status: ");
        builder.append(status).append("\n");
        builder.append("Client: ");
        builder.append(client).append("\n");
        builder.append("Order items: ");
        for (OrderItem item : items) {
            builder.append(item).append("\n");
        }
        builder.append("Total price: $");
        builder.append(String.format("%.2f", total()));

        return builder.toString();
    }
}
