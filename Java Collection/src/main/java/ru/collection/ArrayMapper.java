package ru.collection;

import java.util.Arrays;
import java.util.function.Function;

public class ArrayMapper<T> {
    public T[] arrayMapping(T[] array, Function<T, T> funk){
        return Arrays.stream(array).map(funk).toArray(size -> Arrays.copyOf(array, size));
    }
}
