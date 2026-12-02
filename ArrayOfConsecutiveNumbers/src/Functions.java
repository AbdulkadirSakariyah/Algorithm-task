public class Functions {
    public int getNumberOfConsecutiveNumbers(int[] array) {
        int consecutiveCount = 0;
        for (int index = 0; index < array.length; index++) {
            for (int secondIndex = 0; secondIndex < array.length; secondIndex++) {
                if (array[index] + 1 == array[secondIndex] && index != secondIndex && array[index] != array[secondIndex]) {
                    consecutiveCount++;
                }
            }
        }
        return consecutiveCount + 1;
    }
}