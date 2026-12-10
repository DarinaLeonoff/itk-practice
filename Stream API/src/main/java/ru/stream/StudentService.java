package ru.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public void add(Student student){
        students.add(student);
    }

    public Map<String, Double> getAverage(){
        return students.stream().flatMap(student -> student.getGrades().entrySet().stream())
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                Collectors.averagingInt(Map.Entry::getValue)));

    }

    static class Student {
        private String name;
        private Map<String, Integer> grades;

        public Student(String name, Map<String, Integer> grades) {
            this.name = name;
            this.grades = grades;
        }

        public Map<String, Integer> getGrades() {
            return grades;
        }
    }
}
