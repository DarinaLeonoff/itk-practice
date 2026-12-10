package ru.collection;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateCounter <T> {
    public Map<T, Long> count(T[] array){
        return Arrays.stream(array).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }
}
