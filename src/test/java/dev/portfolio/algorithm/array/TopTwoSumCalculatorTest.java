package dev.portfolio.algorithm.array;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TopTwoSumCalculatorTest {

    private final TopTwoSumCalculator calculator = new TopTwoSumCalculator();

    @Test
    @DisplayName("순서가 섞인 배열에서 가장 큰 두 원소의 합을 구한다")
    void sumsTwoLargestValues() {
        assertEquals(7, calculator.solve(new int[]{1, 4, 2, 3}));
    }

    @Test
    @DisplayName("서로 다른 위치의 같은 최댓값도 함께 선택한다")
    void includesDuplicateMaximum() {
        assertEquals(10, calculator.solve(new int[]{5, 5, 1}));
    }

    @Test
    @DisplayName("음수만 있어도 가장 큰 합을 구한다")
    void handlesNegativeValues() {
        assertEquals(-5, calculator.solve(new int[]{-5, -2, -3}));
    }

    @Test
    @DisplayName("원소가 두 개이면 순서와 관계없이 둘의 합을 반환한다")
    void handlesTwoElements() {
        assertEquals(5, calculator.solve(new int[]{-2, 7}));
        assertEquals(5, calculator.solve(new int[]{7, -2}));
    }

    @Test
    @DisplayName("하나의 최댓값을 두 번 선택하지 않는다")
    void usesDistinctPositions() {
        assertEquals(9, calculator.solve(new int[]{8, 1, -3}));
    }

    @Test
    @DisplayName("오름차순과 내림차순에서도 두 값을 올바르게 갱신한다")
    void handlesSortedOrders() {
        assertEquals(7, calculator.solve(new int[]{1, 2, 3, 4}));
        assertEquals(7, calculator.solve(new int[]{4, 3, 2, 1}));
    }

    @Test
    @DisplayName("0과 음수가 섞인 경우도 처리한다")
    void handlesZeros() {
        assertEquals(-1, calculator.solve(new int[]{-3, 0, -1}));
        assertEquals(0, calculator.solve(new int[]{0, -1, 0}));
    }

    @Test
    @DisplayName("최대 길이에서 원소의 최댓값과 최솟값을 처리한다")
    void handlesBoundaryValuesAtMaximumLength() {
        int[] numbers = new int[100];
        Arrays.fill(numbers, 1_000);
        assertEquals(2_000, calculator.solve(numbers));

        Arrays.fill(numbers, -1_000);
        assertEquals(-2_000, calculator.solve(numbers));
    }

    @Test
    @DisplayName("원본 배열을 변경하지 않는다")
    void preservesOriginalArray() {
        int[] numbers = {1, 4, 2, 3};

        assertEquals(7, calculator.solve(numbers));

        assertArrayEquals(new int[]{1, 4, 2, 3}, numbers);
    }
}
