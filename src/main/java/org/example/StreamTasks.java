package org.example;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class StreamTasks {

    public static final int SIZE = 10_000_000;
    public static final int MIN = 1;
    public static final int MAX = 100;

    public static List<Integer> generateData() {
        Random random = new Random(123); // seed для відтворюваності
        return random.ints(SIZE, MIN, MAX + 1)
                .boxed()
                .collect(Collectors.toList());
    }

    ////////// Stream API

    // сума елеменьтів
    public static long sumStream(List<Integer> data) {
        return data.stream()
                .mapToLong(Integer::longValue)
                .sum();
    }

    // середнє значення елементів колекції
    public static double averageStream(List<Integer> data) {
        return data.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    // стандартне відхилення
    public static double stdDevStream(List<Integer> data) {
        double mean = averageStream(data);

        double variance = data.stream()
                .mapToDouble(x -> Math.pow(x - mean, 2))
                .average()
                .orElse(0.0);

        return Math.sqrt(variance);
    }

    // множення на 2 кожен елемент вихідної колекції
    public static List<Integer> multiplyByTwoStream(List<Integer> data) {
        return data.stream()
                .map(x -> x * 2)
                .collect(Collectors.toList());
    }

    // відфільтрувати елементи колекції таким чином, щоб залишились лише парні значення, які діляться на 3 націло
    public static List<Integer> filterEvenAndDivBy3Stream(List<Integer> data) {
        return data.stream()
                .filter(x -> x % 2 == 0 && x % 3 == 0)
                .collect(Collectors.toList());
    }

    ////////// Parallel Stream

    // сума елеменьтів
    public static long sumParallel(List<Integer> data) {
        return data.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();
    }

    // середнє значення елементів колекції
    public static double averageParallel(List<Integer> data) {
        return data.parallelStream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    // стандартне відхилення
    public static double stdDevParallel(List<Integer> data) {
        double mean = averageParallel(data);

        double variance = data.parallelStream()
                .mapToDouble(x -> Math.pow(x - mean, 2))
                .average()
                .orElse(0.0);

        return Math.sqrt(variance);
    }


    // множення на 2 кожен елемент вихідної колекції
    public static List<Integer> multiplyByTwoParallel(List<Integer> data) {
        return data.parallelStream()
                .map(x -> x * 2)
                .collect(Collectors.toList());
    }

    // відфільтрувати елементи колекції таким чином, щоб залишились лише парні значення, які діляться на 3 націло
    public static List<Integer> filterEvenAndDivBy3Parallel(List<Integer> data) {
        return data.parallelStream()
                .filter(x -> x % 2 == 0 && x % 3 == 0)
                .collect(Collectors.toList());
    }
}