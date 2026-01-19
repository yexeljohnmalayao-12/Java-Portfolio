package com.store.main;
import com.store.order.*;
import java.util.ArrayList;
import java.util.Iterator;
public class OrderApp {
    public static void main(String[] args) {
        ArrayList<Order> orders = new ArrayList<>();
        orders.add(new OnlineOrder(12411, 100));
        orders.add(new OnlineOrder(43141, 200));
        orders.add(new OnlineOrder(68932, 300));

        orders.get(1).setAmount(-500);//negative test
        for (Order order : orders) {
            order.processOrder();
            if (order instanceof OnlineOrder) {
                    ((OnlineOrder) order).pay();
            }
        }

        Iterator<Order> iterator = orders.iterator();
        while (iterator.hasNext()) {
            Order order = iterator.next();
            System.out.println(order.getOrderSummary());

            if (order.getStatus() == OrderStatus.CANCELLED) {
                iterator.remove();
            }
        }
    }
}
