package entities;

import entities.enums.OrderStatus;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class Order {
    
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    
    private OrderStatus status;
    private Date moment;
    
    private Client client;
    private List <OrderItem> itens = new ArrayList<>();

    public Order() {
    }

    public Order(Date moment, List<OrderItem> itens) {
        this.moment = moment;
        this.itens = itens;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Date getMoment() {
        return moment;
    }

    public void setMoment(Date moment) {
        this.moment = moment;
    }

    private void addItem(OrderItem item) {
        itens.add(item);
    }
    
    private void removeItem(OrderItem item) {
        itens.remove(item);
    }
    
    public double total() {
        double som = 0.0;
        for (OrderItem item : itens) { 
            som += item.subTotal();
        }
        return som;
    }
    
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order moment: ");
        sb.append(sdf.format(moment) + "\n");
        sb.append("Order status: ");
        sb.append(status + "\n");
        sb.append("Client: ");
        sb.append(client + "\n");
        sb.append("Order items:\n");
        for (OrderItem item : itens) {
            sb.append(item + "\n");
        }
        sb.append("Total price: $");
        sb.append(String.format("%.2f", total()));
        return sb.toString();
	}
}
