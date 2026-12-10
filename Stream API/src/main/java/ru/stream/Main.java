package ru.stream;

import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        OrderService service = new OrderService();
        service.add("Laptop", 1200.0);
        service.add("Smartphone", 800.0);
        service.add("Laptop", 1500.0);
        service.add("Tablet", 500.0);
        service.add("Smartphone", 900.0);

        Map<String, Double> res = service.group();
        for (Map.Entry<String, Double> pair : res.entrySet()) {
            System.out.println(pair.getKey() + ": " + pair.getValue());
        }
    }
}