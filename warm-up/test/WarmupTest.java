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
        assertEquals(-1, warmup.getSecondLargest(new int[] {5,5,5}));
        assertEquals(1, warmup.getSecondLargest(new int[] {1,2}));
    }
    @Test
    public void testToCheckIfTheGivenStringIsAPalindrome(){
        assertTrue(warmup.isPalindrome("A man, a plan, a canal : Panama"));
        assertFalse(warmup.isPalindrome("race a car"));
        assertTrue(warmup.isPalindrome(""));
    }
    @Test
    public void testThatTheWordsAreAnagramsOrNot(){
        assertTrue(warmup.isAnagram("listen", "silent"));
        assertFalse(warmup.isAnagram("rat", "car"));
        assertFalse(warmup.isAnagram("aab", "abb"));
    }

    @Test
    public void testThatTwoNumbersSumTOANumber(){
        assertArrayEquals(new int[]{0, 1}, warmup.twoSum(new int[]{2, 7, 11, 15}, 9));
        assertArrayEquals(new int[]{1, 2}, warmup.twoSum(new int[]{3, 2, 4}, 6));
        assertArrayEquals(new int[]{-1, -1}, warmup.twoSum(new int[]{1, 2}, 10));
    }

    @Test
    public void testWhenDuplicatesRemovedFromGivenSortedArray_NewArrayLength(){
        assertEquals(4, warmup.removeDuplicates(new int[]{1, 1, 2, 3, 3, 3, 4}));
        assertEquals(5, warmup.removeDuplicates(new int[]{1, 2, 2, 3, 3, 4, 5}));
        assertEquals(2, warmup.removeDuplicates(new int[]{1, 1, 1, 2, 2, 2, 2}));
    }
    @Test
    public void rotateTheArrayFromTheGivenIndex(){
        int[] numbers = {1, 2, 3, 4, 5, 6, 7};
        warmup.rotate(numbers, 3);
        assertArrayEquals(new int[]{5, 6, 7, 1, 2, 3, 4}, numbers);
        warmup.rotate(numbers, 10);
        assertArrayEquals(new int[]{5, 6, 7, 1, 2, 3, 4}, numbers);
    }
    @Test
    public void searchForTargetInAnArrayAndReturnItsIndex(){
        assertEquals(2, warmup.searchInsert(new int[]{1, 3, 5, 6}, 5));
        assertEquals(1, warmup.searchInsert(new int[]{1, 3, 5, 6}, 2));
        assertEquals(4, warmup.searchInsert(new int[]{1, 3, 5, 6}, 7));
        assertEquals(0, warmup.searchInsert(new int[]{1, 3, 5, 6}, 0));
    }
    @Test
    public void testForTheNumberOfShiftsHappensInTheSortingOfArray(){
        assertEquals(9, warmup.insertionSort(new int[]{5, 2, 4, 6, 1, 3}));
    }
    @Test
    public void testToGetTheLongestCommonPrefixInStrings(){
        assertEquals("fl", warmup.commonPrefix(new String[]{"flower", "flow", "flight"}));
        assertEquals("", warmup.commonPrefix(new String[]{"dog", "racecar", "car"}));
        assertEquals("alone", warmup.commonPrefix(new String[]{"alone"}));
    }
    @Test
    public void testToMergeTwoSortedArrays_AndRemainsSorted(){
        assertEquals(new int[]{1, 2, 3, 4, 5, 6, 8}, warmup.merge(new int[]{1, 3, 5}, new int[]{2, 4, 6, 8}));
        assertEquals(new int[]{1}, warmup.merge(new int[]{1}, new int[]{}));
        assertEquals(new int[]{1,1,1}, warmup.merge(new int[]{1, 1}, new int[]{1}));
    }
    @Test
    public void testThatAllZerosAreMoved(){
        assertArrayEquals(new int[]{1, 3, 12, 0, 0},warmup.moveZeros(new int[]{0, 1, 0, 3, 12}));
        assertArrayEquals(new int[]{0, 0},warmup.moveZeros(new int[]{0, 0}));
        assertArrayEquals(new int[]{5},warmup.moveZeros(new int[]{5}));
    }

}
