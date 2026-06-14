package pl.kiraga.example.coursera.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RandomStringGeneratorTest {

    /**
     * Tests for the alphabetic method in the RandomStringGenerator class.
     * The alphabetic method generates a random string of alphabetic characters of the specified length.
     */

    @Test
    void shouldReturnEmptyStringWhenZeroLengthIsProvided() {
        // Given
        int length = 0;

        // When
        String result = RandomStringGenerator.alphabetic(length);

        // Then
        assertNotNull(result);
        assertEquals(0, result.length());
    }

    @Test
    void shouldReturnStringOfGivenLengthWhenPositiveLengthIsProvided() {
        // Given
        int length = 10;

        // When
        String result = RandomStringGenerator.alphabetic(length);

        // Then
        assertNotNull(result);
        assertEquals(length, result.length());
    }

    @Test
    void shouldContainOnlyLowercaseAlphabeticCharactersWhenValidLengthIsProvided() {
        // Given
        int length = 15;

        // When
        String result = RandomStringGenerator.alphabetic(length);

        // Then
        assertNotNull(result);
        assertTrue(result.chars().allMatch(c -> c >= 'a' && c <= 'z'));
    }

    @Test
    void shouldThrowExceptionWhenNegativeLengthIsProvided() {
        // Given
        int length = -5;

        // When & Then
        assertThrows(IllegalArgumentException.class, () -> RandomStringGenerator.alphabetic(length));
    }

}