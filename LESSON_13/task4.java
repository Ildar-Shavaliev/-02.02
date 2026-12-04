package org.example;

import java.util.HashMap;
import java.util.Map;

public class Main {

    private Map<String, Integer> orders = new HashMap<>();

    public static void main(String[] args) {
        Main pizzeria = new Main();
        pizzeria.openPizzeria();
        pizzeria.printStatistics();
    }

    private void openPizzeria() {
        newOrder("Леонардо");
        newOrder("Донателло");
        newOrder("Рафаэль");
        newOrder("Леонардо");
        newOrder("Микеланджело");
        newOrder("Шреддер");
        newOrder("Донателло");
    }

    private void newOrder(String clientName) {
        int count = orders.getOrDefault(clientName, 0);
        orders.put(clientName, count + 1);
    }

    private void printStatistics() {
        int total = 0;
        for (Map.Entry<String, Integer> entry : orders.entrySet()) {
            System.out.println("Заказов от " + entry.getKey() + ": " + entry.getValue());
            total += entry.getValue();
        }
        System.out.println("Всего заказов: " + total);
    }
}