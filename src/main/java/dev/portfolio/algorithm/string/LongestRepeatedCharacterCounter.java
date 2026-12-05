package dev.portfolio.algorithm.string;

/**
 * 같은 문자가 연속으로 나오는 구간 중 가장 긴 구간의 길이를 반환한다.
 *
 * <p>대문자와 소문자는 서로 다른 문자로 취급한다.</p>
 * <ul>
 *     <li>"aaabbc" → 3</li>
 *     <li>"abbcccc" → 4</li>
 *     <li>"abc" → 1</li>
 *     <li>"aAa" → 1</li>
 * </ul>
 *
 * <p>제한 조건: text의 길이는 1 이상 100 이하이며, 영문 대소문자로만 이루어져 있다.</p>
 */
public class LongestRepeatedCharacterCounter {

    public int solve(String text) {
        int currentLength = 1;
        int maxLength = 1;

        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) == text.charAt(i - 1)) {
                currentLength++;
            } else {
                currentLength = 1;
            }

            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }

        return maxLength;
    }
}
