package ru.core;

import java.util.ArrayDeque;
import java.util.Arrays;

public class CustomStringBuilder {

    private char[] value;
    private int count;

    private final History history = new History();

    public CustomStringBuilder() {
        this.value = new char[16];
        this.count = 0;
    }

    public CustomStringBuilder(String str) {
        if (str == null) str = "";
        this.count = str.length();
        this.value = new char[count + 16];

        for (int i = 0; i < count; i++) {
            value[i] = str.charAt(i);
        }
    }

    // Добавление строки
    public CustomStringBuilder append(String str) {
        if(str == null) {
            return this;
        }
        // создание снапшота
        history.add(this.value, this.count);

        ensureCapacity(count + str.length());

        for (int i = 0; i < str.length(); i++) {
            value[count++] = str.charAt(i);
        }
        return this;
    }

    // Удаление символов в диапазоне [start, end)
    public CustomStringBuilder delete(int start, int end) {
        if (start < 0 || end > count || start > end) {
            throw new IndexOutOfBoundsException();
        }

        // создание снапшота
        history.add(this.value, this.count);

        int length = count - end;

        System.arraycopy(value, end, value, start, length);

        count -= (end - start);

        return this;
    }

    // Переворот строки
    public CustomStringBuilder reverse() {
        // создание снапшота
        history.add(this.value, this.count);

        int left = 0;
        int right = count - 1;

        while (left < right) {
            char temp = value[left];
            value[left] = value[right];
            value[right] = temp;

            left++;
            right--;
        }

        return this;
    }

    // Увеличение вместимости массива
    private void ensureCapacity(int minCapacity) {
        if (minCapacity > value.length) {
            int newCapacity = Math.max(value.length * 2 + 2, minCapacity);
            value = Arrays.copyOf(value, newCapacity);
        }
    }

    @Override
    public String toString() {
        return new String(value, 0, count);
    }

    public CustomStringBuilder undo() {
        if (!history.isEmpty()) {
            Snapshot previousState = history.pop();

            this.value = previousState.getValue();
            this.count = previousState.getCount();
        }

        return this;
    }
}
