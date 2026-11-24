package dev.portfolio.algorithm.array;

/**
 * 서로 다른 위치의 원소 두 개를 골라 만들 수 있는 가장 큰 합을 반환한다.
 *
 * <p>값이 같아도 위치가 다르면 선택할 수 있으며, 원본 배열은 변경하지 않는다.</p>
 * <ul>
 *     <li>[1, 4, 2, 3] → 7</li>
 *     <li>[5, 5, 1] → 10</li>
 *     <li>[-5, -2, -3] → -5</li>
 * </ul>
 *
 * <p>제한 조건: 배열 길이는 2 이상 100 이하이고, 원소는 -1,000 이상 1,000 이하이다.</p>
 */
public class TopTwoSumCalculator {

    public int solve(int[] numbers) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int number : numbers) {
            if (number >= largest) {
                // 기존 최댓값을 두 번째 값으로 옮겨 같은 값도 두 번 선택할 수 있음
                secondLargest = largest;
                largest = number;
            } else if (number > secondLargest) {
                secondLargest = number;
            }
        }

        return largest + secondLargest;
    }
}
