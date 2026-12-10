package ru.core;

import java.util.Arrays;

public class Snapshot {
    private final char[] value;
    private final int count;

    public Snapshot(char[] value, int count) {
        this.value = Arrays.copyOf(value, value.length);
        this.count = count;
    }

    public char[] getValue() {
        return Arrays.copyOf(value, value.length);
    }

    public int getCount() {
        return count;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Snapshot snapshot = (Snapshot) obj;

        return count == snapshot.count
                && Arrays.equals(value, snapshot.value);
    }

    @Override
    public int hashCode() {
        return 31 * Arrays.hashCode(value) + count;
    }
}
