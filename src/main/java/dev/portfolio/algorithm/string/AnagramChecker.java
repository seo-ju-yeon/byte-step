package dev.portfolio.algorithm.string;

import java.util.Arrays;

/**
 * 두 문자열의 문자 종류와 개수가 모두 같으면 true를 반환한다.
 *
 * <p>문자의 순서는 달라도 되며, 같은 문자열도 애너그램으로 판단한다.</p>
 * <ul>
 *     <li>"listen", "silent" → true</li>
 *     <li>"apple", "papel" → true</li>
 *     <li>"hello", "world" → false</li>
 *     <li>"aab", "abb" → false</li>
 * </ul>
 *
 * <p>제한 조건: 각 문자열의 길이는 1 이상 100 이하이며, 영문 소문자로만 이루어져 있다.</p>
 */
public class AnagramChecker {

    public boolean solve(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        char[] firstCharacters = first.toCharArray();
        char[] secondCharacters = second.toCharArray();

        // 정렬하면 순서가 달라도 문자 종류와 개수가 같을 때 같은 배열이 된다.
        Arrays.sort(firstCharacters);
        Arrays.sort(secondCharacters);

        return Arrays.equals(firstCharacters, secondCharacters);
    }
}
