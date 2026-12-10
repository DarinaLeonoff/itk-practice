package ru.collection;

public class Main {
    public static void main(String[] args) {

        Integer[] numbs = {1, 2, 10, 25, 222};
        ArrayMapper<Integer> mapper = new ArrayMapper<>();

        Integer[] doubleNumbs = mapper.arrayMapping(numbs, x -> x * 2);

        for (Integer i : doubleNumbs){
            System.out.print(i + ", ");
        }
        System.out.println();

        String[] words = {"java", "spring", "maven"};
        ArrayMapper<String> strMapper = new ArrayMapper<>();

        String[] bigWords = strMapper.arrayMapping(words, String::toUpperCase);

        for (String i : bigWords){
            System.out.print(i + ", ");
        }
        System.out.println();
    }
}