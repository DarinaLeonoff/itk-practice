package ru.stream;

import java.util.Map;
import java.util.concurrent.ForkJoinPool;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //practice 1
        OrderService service = new OrderService();
        service.add("Laptop", 1200.0);
        service.add("Smartphone", 800.0);
        service.add("Laptop", 1500.0);
        service.add("Tablet", 500.0);
        service.add("Smartphone", 900.0);

        System.out.println("practice 1");
        Map<String, Double> res = service.group();
        for (Map.Entry<String, Double> pair : res.entrySet()) {
            System.out.println(pair.getKey() + ": " + pair.getValue());
        }

        //practice 2
        StudentService studentService = new StudentService();
        studentService.add(new StudentService.Student("Student1", Map.of("Math", 90, "Physics", 85)));
        studentService.add(new StudentService.Student("Student2", Map.of("Math", 95, "Physics", 88)));
        studentService.add(new StudentService.Student("Student3", Map.of("Math", 88, "Chemistry", 92)));
        studentService.add(new StudentService.Student("Student4", Map.of("Physics", 78, "Chemistry", 85)));

        System.out.println();
        System.out.println("practice 2");
        Map<String, Double> average = studentService.getAverage();
        for (Map.Entry<String, Double> pair : average.entrySet()) {
            System.out.println(pair.getKey() + ": " + pair.getValue());
        }

        //practice 3
        System.out.println();
        System.out.println("practice 3");
        int n = 5; // Вычисление факториала для числа 10

        ForkJoinPool forkJoinPool = new ForkJoinPool();
        FactorialTask factorialTask = new FactorialTask(n);

        long result = forkJoinPool.invoke(factorialTask);

        System.out.println("Факториал " + n + "! = " + result);
    }
}