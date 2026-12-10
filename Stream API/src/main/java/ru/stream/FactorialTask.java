package ru.stream;

import java.util.Objects;
import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {
    private final Long n;
    private final Long start;

    public FactorialTask(long n) {
        this.n = n;
        start = 1L;
    }
    public FactorialTask(Long start, Long n){
        this.n = n;
        this.start = start;
    }

    @Override
    protected Long compute() {
        if (n - start <= 1) {
            return start == n ? n : start * n;
        }

        Long middle = start + (n-start)/2;

        FactorialTask left = new FactorialTask(start, middle);
        FactorialTask right = new FactorialTask(middle+1, n);
        left.fork();
        Long rightRes = right.compute();
        Long leftRes = left.join();
        return rightRes*leftRes;
    }
}
