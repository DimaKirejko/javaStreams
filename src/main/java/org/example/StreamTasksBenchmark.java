package org.example;

import org.openjdk.jmh.annotations.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(1)
public class StreamTasksBenchmark {

    private List<Integer> data;

    @Setup(Level.Trial)
    public void setUp() {
        data = StreamTasks.generateData();
    }

    @Benchmark
    public long sumStream() {
        return StreamTasks.sumStream(data);
    }

    @Benchmark
    public double averageStream() {
        return StreamTasks.averageStream(data);
    }

    @Benchmark
    public double stdDevStream() {
        return StreamTasks.stdDevStream(data);
    }

    @Benchmark
    public List<Integer> multiplyByTwoStream() {
        return StreamTasks.multiplyByTwoStream(data);
    }

    @Benchmark
    public List<Integer> filterEvenAndDivBy3Stream() {
        return StreamTasks.filterEvenAndDivBy3Stream(data);
    }

    @Benchmark
    public long sumParallel() {
        return StreamTasks.sumParallel(data);
    }

    @Benchmark
    public double averageParallel() {
        return StreamTasks.averageParallel(data);
    }

    @Benchmark
    public double stdDevParallel() {
        return StreamTasks.stdDevParallel(data);
    }

    @Benchmark
    public List<Integer> multiplyByTwoParallel() {
        return StreamTasks.multiplyByTwoParallel(data);
    }

    @Benchmark
    public List<Integer> filterEvenAndDivBy3Parallel() {
        return StreamTasks.filterEvenAndDivBy3Parallel(data);
    }
}