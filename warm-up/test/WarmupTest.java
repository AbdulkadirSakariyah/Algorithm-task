import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class WarmupTest {
    private Warmup warmup;
    @BeforeEach
    public void setUp(){
        warmup = new Warmup();
    }
    @Test
    public void testToGetThe_SecondLargestInTheArray(){
        int[] numbers = {4,9,2,9,7};
        assertEquals(7, warmup.getSecondLargest(numbers));
    }
//    @Test
//    public void testToCheckIfTheGivenStringIsAPalindrome(){
//        assertTrue(warmup.isPalindrome("A man, a plan, a canal : Panama"));
//        assertFalse(warmup.isPalindrome("race a car"));
//        assertTrue(warmup.isPalindrome(""));
//    }
    @Test
    public void testThatTheWordsAreAnagramsOrNot(){
        assertTrue(warmup.isAnagram("listen", "silent"));
        assertFalse(warmup.isAnagram("rat", "car"));
        assertFalse(warmup.isAnagram("aab", "abb"));
    }
}
