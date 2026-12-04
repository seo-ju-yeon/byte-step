package dev.portfolio.algorithm.string;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnagramCheckerTest {

    private final AnagramChecker checker = new AnagramChecker();

    @Test
    @DisplayName("문자 순서만 다르면 애너그램으로 판단한다")
    void acceptsReorderedCharacters() {
        assertTrue(checker.solve("listen", "silent"));
    }

    @Test
    @DisplayName("중복 문자의 개수가 같으면 애너그램으로 판단한다")
    void acceptsMatchingRepeatedCharacters() {
        assertTrue(checker.solve("apple", "papel"));
    }

    @Test
    @DisplayName("길이가 같아도 문자 종류가 다르면 false를 반환한다")
    void rejectsDifferentCharacters() {
        assertFalse(checker.solve("hello", "world"));
    }

    @Test
    @DisplayName("문자 종류가 같아도 개수가 다르면 false를 반환한다")
    void rejectsDifferentCharacterCounts() {
        assertFalse(checker.solve("aab", "abb"));
    }

    @Test
    @DisplayName("어느 쪽이든 길이가 다르면 false를 반환한다")
    void rejectsDifferentLengths() {
        assertFalse(checker.solve("ab", "abc"));
        assertFalse(checker.solve("abc", "ab"));
    }

    @Test
    @DisplayName("같은 문자열도 애너그램으로 판단한다")
    void acceptsIdenticalStrings() {
        assertTrue(checker.solve("java", "java"));
    }

    @Test
    @DisplayName("길이가 1인 문자열의 일치 여부를 확인한다")
    void handlesSingleCharacter() {
        assertTrue(checker.solve("a", "a"));
        assertFalse(checker.solve("a", "z"));
    }

    @Test
    @DisplayName("최대 길이에서도 순서와 문자 개수를 확인한다")
    void handlesMaximumLength() {
        String first = "a".repeat(50) + "z".repeat(50);

        assertTrue(checker.solve(first, "za".repeat(50)));
        assertFalse(checker.solve(first, "a".repeat(51) + "z".repeat(49)));
    }
}
