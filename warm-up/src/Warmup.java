import java.util.*;

public class Warmup {

    public int getSecondLargest(int [] numbers){
        int largest = -1;
        int secondLargest = -1;

        for(int number : numbers){
            if(number > largest){
                secondLargest = largest;
                largest = number;
            }
            else if(number > secondLargest && number < largest) {
                secondLargest = number;
            }

        }
        return secondLargest;
    }

    public boolean isPalindrome(String word){
        String newString = "";
        word = word.toLowerCase();
        for(int index = 0; index < word.length(); index++){
            if(Character.isLetter(word.charAt(index))){
                newString += word.charAt(index);
            }
        }
        int left = 0;
        int right = newString.length() - 1;
        while (left < right){
            if(newString.charAt(left) != newString.charAt(right))return false;
            left++;
            right--;
        }
        return true;
    }


    public boolean isAnagram(String firstWord, String secondWord) {
        int count = 0;
        for (int index = 0; index < firstWord.length(); index++) {
            for (int secondIndex = 0; secondIndex < secondWord.length(); secondIndex++) {
                if (firstWord.charAt(index) == secondWord.charAt(secondIndex)) {
                    count++;
                }
            }
        }
        return count == firstWord.length();
    }

    public int[] twoSum(int[] numbers, int target) {
        int firstIndex = -1;
        int index2 = -1;
        for (int index = 0; index < numbers.length; index++) {
            for (int secondIndex = index + 1; secondIndex < numbers.length; secondIndex++) {
                if(numbers[index] + numbers[secondIndex] == target) {
                    firstIndex = index;
                    index2 = secondIndex;
                    break;
                }
            }
        }
        return new int[]{firstIndex,index2};
    }
    // O(n) -> Linear time
    public int removeDuplicates(int[] numbers) {
        if (numbers.length == 0)return 0;
        StringBuilder store = new StringBuilder();
        for (int index = 0; index < numbers.length; index++) {
            String number = String.valueOf(numbers[index]);
            if(!store.toString().contains(number)){
               store.append(number);
            }
        }
        return store.length();
    }

    void rotate(int[] numbers, int givenIndex) {
        if(givenIndex > numbers.length)return;
        int rotateIndex = 0;
        do {
            for (int index = givenIndex + 1; index < numbers.length; index++) {
                int temp = numbers[index];
                numbers[index] = numbers[rotateIndex];
                numbers[rotateIndex] = temp;
                rotateIndex++;
            }
        } while (rotateIndex != numbers.length - 1);
    }


    public int searchInsert(int[] numbers, int target) {
        boolean isAbsent = true;
        for(int index = 0; index < numbers.length; index++){
            if(numbers[index] == target){
                return index;
            }

            if(numbers[index] > target){
                return index;
            }
        }
        if(isAbsent){
            return numbers.length;
        }
        return -1;
    }

    public int insertionSort(int[] numbers) {
        return 0;
    }

    public String commonPrefix(String[] strings) {
        String store = "";
        String word = strings[0];
        for (int index = 0; index < word.length(); index++) {
            char compare = word.charAt(index);
            int commonTracker = 0;
            for(int secondIndex = 1; secondIndex < strings.length; secondIndex++){
                if(compare == strings[secondIndex].charAt(index)){
                    commonTracker++;
                }
            }
            if(commonTracker == strings.length - 1){
                store += compare;
            }
            else if(commonTracker != strings.length - 1){
                return store;
            }

        }
        return store;
    }

    public int[] merge(int[] firstArray, int[] secondArray) {
        int[] newArray = new int[firstArray.length + secondArray.length];
        for(int index = 0; index < newArray.length; index++){
        }
        return null;
    }

    public int[] moveZeros(int[] array) {
        for(int index = 0; index < array.length; index++){
            for(int secondIndex = index + 1; secondIndex < array.length; secondIndex++){
                if(array[index] == 0){
                    int temp = array[index];
                    array[index] = array[secondIndex];
                    array[secondIndex] = temp;
                }
            }
        }
        return array;
    }
}
