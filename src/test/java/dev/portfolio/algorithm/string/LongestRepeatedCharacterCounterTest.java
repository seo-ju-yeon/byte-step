package dev.portfolio.algorithm.string;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LongestRepeatedCharacterCounterTest {

    private final LongestRepeatedCharacterCounter counter = new LongestRepeatedCharacterCounter();

    @Test
    @DisplayName("처음 구간이 가장 길면 그 길이를 반환한다")
    void findsLongestRunAtBeginning() {
        assertEquals(3, counter.solve("aaabbc"));
    }

    @Test
    @DisplayName("마지막 구간이 가장 길어도 확인한다")
    void findsLongestRunAtEnd() {
        assertEquals(4, counter.solve("abbcccc"));
    }

    @Test
    @DisplayName("중간 구간이 가장 길면 그 길이를 반환한다")
    void findsLongestRunInMiddle() {
        assertEquals(4, counter.solve("abbbbcc"));
    }

    @Test
    @DisplayName("연속된 같은 문자가 없으면 1을 반환한다")
    void handlesDistinctNeighbors() {
        assertEquals(1, counter.solve("abc"));
    }

    @Test
    @DisplayName("대문자와 소문자를 구분한다")
    void distinguishesLetterCase() {
        assertEquals(1, counter.solve("aAa"));
        assertEquals(3, counter.solve("aaAAAa"));
    }

    @Test
    @DisplayName("떨어진 같은 문자의 구간을 합치지 않는다")
    void keepsSeparateRuns() {
        assertEquals(2, counter.solve("aabaa"));
    }

    @Test
    @DisplayName("길이가 1인 문자열은 1을 반환한다")
    void handlesSingleCharacter() {
        assertEquals(1, counter.solve("Z"));
    }

    @Test
    @DisplayName("최대 길이에서 모든 문자가 같으면 전체 길이를 반환한다")
    void handlesMaximumLengthRepeatedText() {
        assertEquals(100, counter.solve("a".repeat(100)));
    }

    @Test
    @DisplayName("최대 길이에서 문자가 번갈아 나오면 1을 반환한다")
    void handlesMaximumLengthAlternatingText() {
        assertEquals(1, counter.solve("ab".repeat(50)));
    }
}
