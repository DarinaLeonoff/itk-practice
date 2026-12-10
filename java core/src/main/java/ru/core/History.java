package ru.core;

import java.util.ArrayDeque;
import java.util.Deque;

public class History {
    private final Deque<Snapshot> history = new ArrayDeque<>();

    public void add(char[] value, int count){
        Snapshot last = history.peek();
        Snapshot newShot = new Snapshot(value, count);
        if(last == null || !last.equals(newShot)) {
            history.push(new Snapshot(value, count));
        }
    }

    public Snapshot pop(){
        return history.pop();
    }

    public boolean isEmpty(){
        return history.isEmpty();
    }
}
