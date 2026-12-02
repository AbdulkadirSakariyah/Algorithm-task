import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FunctionsTest {

    @Test
    public void testTOGetNumberOfConsecutiveNumbersInAnArrayOfNumbers(){
        Functions functions = new Functions();
        int[] numbers = {2,1,5,10,3};
        assertEquals(3,functions.getNumberOfConsecutiveNumbers(numbers));
        int[] secondNumbers = {6,8,7,9,1,3};
        assertEquals(4, functions.getNumberOfConsecutiveNumbers(secondNumbers));
        assertEquals(4, functions.getNumberOfConsecutiveNumbers(new int[]{1, 1, 2, 2, 3, 3, 4, 4}));
    }

}