package lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    // reverse тестүүд
    @Test
    void testReverseEmpty() {
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    void testReverseSingleChar() {
        assertEquals("a", StringUtils.reverse("a"));
    }

    @Test
    void testReverseWord() {
        assertEquals("olleh", StringUtils.reverse("hello"));
    }

    // isBlank тестүүд
    @Test
    void testIsBlankNull() {
        assertTrue(StringUtils.isBlank(null));
    }

    @Test
    void testIsBlankEmpty() {
        assertTrue(StringUtils.isBlank(""));
    }

    @Test
    void testIsBlankNotBlank() {
        assertFalse(StringUtils.isBlank("hello"));
    }

    // capitalize тестүүд
    @Test
    void testCapitalize() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
    }

    @Test
    void testCapitalizeBlank() {
        assertNull(StringUtils.capitalize(null));
    }
}