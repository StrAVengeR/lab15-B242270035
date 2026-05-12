package lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    // Тест 1: хоосон string
    @Test
    void testReverseEmpty() {
        assertEquals("", StringUtils.reverse(""));
    }

    // Тест 2: нэг тэмдэгт
    @Test
    void testReverseSingleChar() {
        assertEquals("a", StringUtils.reverse("a"));
    }

    // Тест 3: ердийн үг
    @Test
    void testReverseWord() {
        assertEquals("olleh", StringUtils.reverse("hello"));
    }
}