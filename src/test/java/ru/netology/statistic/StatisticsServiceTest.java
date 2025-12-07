package ru.netology.statistic;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class StatisticsServiceTest {

    @Test
    void findMax() {
        StatisticsService service = new StatisticsService();

        long[] incomesInBillions = {12, 5, 8, 4, 5, 3, 8, 6, 11, 11, 12};
        long expected = 12;

        long actual = service.findMax(incomesInBillions);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findMaxWithFirstElementAsMax() {
        StatisticsService service = new StatisticsService();

        long[] incomes = {15, 12, 10, 8, 5};
        long expected = 15;

        long actual = service.findMax(incomes);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findMaxWithMaxInMiddle() {
        StatisticsService service = new StatisticsService();

        long[] incomes = {5, 8, 12, 7, 3};
        long expected = 12;

        long actual = service.findMax(incomes);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findMaxWithMaxAtEnd() {
        StatisticsService service = new StatisticsService();

        long[] incomes = {1, 3, 5, 7, 9, 15};
        long expected = 15;

        long actual = service.findMax(incomes);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findMaxWithNegativeNumbers() {
        StatisticsService service = new StatisticsService();

        long[] incomes = {-10, -5, -8, -3, -1};
        long expected = -1;

        long actual = service.findMax(incomes);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findMaxWithSingleElement() {
        StatisticsService service = new StatisticsService();

        long[] incomes = {7};
        long expected = 7;

        long actual = service.findMax(incomes);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findMaxWithAllEqualElements() {
        StatisticsService service = new StatisticsService();

        long[] incomes = {5, 5, 5, 5, 5};
        long expected = 5;

        long actual = service.findMax(incomes);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findMaxWithZero() {
        StatisticsService service = new StatisticsService();

        long[] incomes = {0, -5, 10, 3, 0};
        long expected = 10;

        long actual = service.findMax(incomes);

        Assertions.assertEquals(expected, actual);
    }
}